package com.ocmms.cmms.domain;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface ColumnDisplay {
    String field();

    String displayField();

    String sortField() default "";

    String labelKey();

    String zh();

    String en();

    boolean sortable() default false;

    boolean defaultVisible() default true;

    int width() default 0;

    int order();
}
