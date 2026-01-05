package com.onclass.reporte.domain.exceptions;

import com.onclass.reporte.domain.enums.TechnicalMessage;
import lombok.Getter;

@Getter
public class BusinessException extends ProcessorException {

  public BusinessException(TechnicalMessage technicalMessage) {
    super(technicalMessage.getDescription(), technicalMessage);
  }
}
