package com.jiandong.mxmodeladapter.model;

import java.time.OffsetDateTime;

public record MxHeader(String sender,
					   String receiver,
					   String reference, //  "BizMsgIdr"
					   String messageName, //  "MsgDefIdr"
					   OffsetDateTime creationDate,  // "CreDt"
					   boolean duplicate  // "PssblDplct"
) {

}
