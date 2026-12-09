package com.jiandong.mxmodeladapter.converter;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

import com.jiandong.mxmodeladapter.model.MxHeader;
import com.jiandong.mxmodeladapter.model.MxPacs008;
import com.jiandong.mxmodeladapter.model.MxPacs009;
import com.prowidesoftware.swift.model.mx.AbstractMX;
import com.prowidesoftware.swift.model.mx.MxPacs00900113;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class Pacs00900113ConverterTests {

	Pacs00900113Converter converter = new Pacs00900113ConverterImpl();

	@Test
	void testParsePacs00900113() throws IOException {
		String xml;
		try (InputStream input = getClass().getResourceAsStream("/pacs009/pacs00900113.xml")) {
			assertThat(input).as("Test XML resource should exist").isNotNull();
			xml = new String(input.readAllBytes(), StandardCharsets.UTF_8);
		}

		AbstractMX mx = AbstractMX.parse(xml);
		assertThat(mx).isInstanceOf(MxPacs00900113.class);

		MxPacs009 pacs009 = converter.convert((MxPacs00900113) mx);

		MxHeader mxHeader = pacs009.mxHeader();

		assertThat(mxHeader).extracting(MxHeader::sender, MxHeader::receiver,
						MxHeader::reference, MxHeader::creationDate,
						MxHeader::duplicate)
				.containsExactly("BANKUS33XXX", "BANKGB2LXXX",
						"MSG-20260520-0001", OffsetDateTime.parse("2026-05-20T10:30:00Z"),
						false);

		assertThat(pacs009).extracting(MxPacs009::messageId, MxPacs009::creationDateTime,
						MxPacs009::settlementMethod, MxPacs009::numOfTransactions)
				.containsExactly("MSG-20260520-0001", OffsetDateTime.parse("2026-05-20T10:30:00Z"),
						"INDA", "1");

		assertThat(pacs009.creditTransferTransactions())
				.hasSize(1)
				.first()
				.satisfies(tx -> {
					Assertions.assertThat(tx).extracting(
							MxPacs009.CreditTransferTransaction::instructionId,
							MxPacs009.CreditTransferTransaction::endToEndId,
							MxPacs009.CreditTransferTransaction::uetr,
							MxPacs009.CreditTransferTransaction::currency,
							MxPacs009.CreditTransferTransaction::settlementAmount,
							MxPacs009.CreditTransferTransaction::settlementDate,
							MxPacs009.CreditTransferTransaction::instructingAgentBIC,
							MxPacs009.CreditTransferTransaction::instructedAgentBIC,
							MxPacs009.CreditTransferTransaction::debtorDetails,
							MxPacs009.CreditTransferTransaction::creditorDetails
					).containsExactly(
							null,
							"E2E-20260520-001",
							"f81d4fae-7dec-41d0-a765-00a0c91e6bf6",
							"USD",
							new BigDecimal("1500.00"),
							LocalDate.parse("2026-07-14"),
							null,
							null,
							new MxPacs009.Customer(
									"1234567890",
									"BANKUS33XXX",
									"Debtor Bank Name",
									null,
									null,
									null),
							new MxPacs009.Customer(
									"9876543210",
									"BANKGB2LXXX",
									"Creditor Bank Name",
									null,
									null,
									null)
					);
				});
	}

}
