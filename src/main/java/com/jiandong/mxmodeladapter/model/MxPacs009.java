package com.jiandong.mxmodeladapter.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

public record MxPacs009(
		MxHeader mxHeader,
		String messageId, // "MsgId"
		OffsetDateTime creationDateTime, // "CreDtTm"
		String numOfTransactions, // "NbOfTxs"
		String settlementMethod, // "SttlmMtd"
		List<CreditTransferTransaction> creditTransferTransactions // "CdtTrfTxInf"
) implements IModel {

	public record CreditTransferTransaction(
			String instructionId, // "InstrId"
			String endToEndId, // "EndToEndId"
			String uetr, // "UETR"
			String currency, // "intrBkSttlmAmt/Ccy"
			BigDecimal settlementAmount, // "intrBkSttlmAmt/Amt"
			LocalDate settlementDate, // "IntrBkSttlmDt"
			String instructingAgentBIC, // "InstgAgt/FinInstnId/BICFI"
			String instructedAgentBIC, // "InstdAgt/FinInstnId/BICFI"
			Customer debtorDetails, // "Dbtr"
			Customer creditorDetails // "Cdtr"
	) {

	}

	public record Customer(
			String accountId,
			String agentBic,
			String name, // "Nm"
			String townName, // "PstlAdr/TwnNm"
			String country, // "PstlAdr/Ctry"
			List<String> addressLine // "PstlAdr/AdrLine"
	) {

	}

}
