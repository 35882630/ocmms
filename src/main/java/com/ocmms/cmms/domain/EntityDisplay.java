package com.ocmms.cmms.domain;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface EntityDisplay {
    String route();

    String table();

    String labelKey();

    String zh();

    String en();

    ColumnDisplay[] columns();
}
