package com.jiandong.mxmodeladapter.converter;

import java.util.Optional;

import com.jiandong.mxmodeladapter.model.MxPacs009;
import com.prowidesoftware.swift.model.mx.MxPacs00900113;
import com.prowidesoftware.swift.model.mx.dic.BranchAndFinancialInstitutionIdentification8;
import com.prowidesoftware.swift.model.mx.dic.CashAccount40;
import com.prowidesoftware.swift.model.mx.dic.CreditTransferTransaction79;
import com.prowidesoftware.swift.model.mx.dic.GenericAccountIdentification1;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(uses = {MxHeaderConverter.class})
public interface Pacs00900113Converter extends ModelConverter<MxPacs00900113, MxPacs009> {

	@Override
	@Mapping(target = "mxHeader", source = "appHdr")
	@Mapping(target = "messageId", source = "FICdtTrf.grpHdr.msgId")
	@Mapping(target = "creationDateTime", source = "FICdtTrf.grpHdr.creDtTm")
	@Mapping(target = "numOfTransactions", source = "FICdtTrf.grpHdr.nbOfTxs")
	@Mapping(target = "settlementMethod", source = "FICdtTrf.grpHdr.sttlmInf.sttlmMtd")
	@Mapping(target = "creditTransferTransactions", source = "FICdtTrf.cdtTrfTxInf")
	MxPacs009 convert(MxPacs00900113 source);

	@Mapping(target = "instructionId", source = "pmtId.instrId")
	@Mapping(target = "endToEndId", source = "pmtId.endToEndId")
	@Mapping(target = "uetr", source = "pmtId.UETR")
	@Mapping(target = "currency", source = "intrBkSttlmAmt.ccy")
	@Mapping(target = "settlementAmount", source = "intrBkSttlmAmt.value")
	@Mapping(target = "settlementDate", source = "intrBkSttlmDt")
	@Mapping(target = "instructingAgentBIC", source = "instgAgt.finInstnId.BICFI")
	@Mapping(target = "instructedAgentBIC", source = "instdAgt.finInstnId.BICFI")
	@Mapping(target = "debtorDetails", expression = "java(mapCustomer(source.getDbtr(), source.getDbtrAcct(), source.getDbtrAgt()))")
	@Mapping(target = "creditorDetails", expression = "java(mapCustomer(source.getCdtr(), source.getCdtrAcct(), source.getCdtrAgt()))")
	MxPacs009.CreditTransferTransaction mapTransaction(CreditTransferTransaction79 source);

	@Mapping(target = "accountId", source = "cashAccount")
	@Mapping(target = "agentBic", source = "customerAgent.finInstnId.BICFI")
	@Mapping(target = "name", source = "customer.finInstnId.nm")
	@Mapping(target = "townName", source = "customer.finInstnId.pstlAdr.twnNm")
	@Mapping(target = "country", source = "customer.finInstnId.pstlAdr.ctry")
	@Mapping(target = "addressLine", source = "customer.finInstnId.pstlAdr.adrLine")
	MxPacs009.Customer mapCustomer(BranchAndFinancialInstitutionIdentification8 customer, CashAccount40 cashAccount,
			BranchAndFinancialInstitutionIdentification8 customerAgent);

	default String mapAccountId(CashAccount40 cashAccount) {
		return Optional.ofNullable(cashAccount)
				.map(CashAccount40::getId)
				.map(id -> Optional
						.ofNullable(id.getIBAN())
						.orElse(Optional.ofNullable(id.getOthr())
								.map(GenericAccountIdentification1::getId)
								.orElse(null)))
				.orElse(null);
	}

}
