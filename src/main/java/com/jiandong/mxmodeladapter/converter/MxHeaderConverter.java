package com.jiandong.mxmodeladapter.converter;

import com.jiandong.mxmodeladapter.model.MxHeader;
import com.prowidesoftware.swift.model.mx.AppHdr;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface MxHeaderConverter {

	@Mapping(target = "sender", expression = "java(source.from())")
	@Mapping(target = "receiver", expression = "java(source.to())")
	@Mapping(target = "reference", expression = "java(source.reference())")
	@Mapping(target = "messageName", expression = "java(source.messageName())")
	@Mapping(target = "creationDate", expression = "java(source.creationDate())")
	@Mapping(target = "duplicate", expression = "java(source.duplicate())")
	MxHeader mapHeader(AppHdr source);

}
