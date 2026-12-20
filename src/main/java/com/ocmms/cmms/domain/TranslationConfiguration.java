package com.ocmms.cmms.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "translation_configuration")
public class TranslationConfiguration {

    @Id
    @NotBlank
    @Size(max = 200)
    @Pattern(regexp = "[A-Za-z0-9_-]+(\\.[A-Za-z0-9_-]+)*")
    @Column(name = "translation_key", length = 200, nullable = false)
    private String key;

    @Size(max = 4000)
    @Column(name = "zh", length = 4000)
    private String zh;

    @Size(max = 4000)
    @Column(name = "en", length = 4000)
    private String en;

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getZh() {
        return zh;
    }

    public void setZh(String zh) {
        this.zh = zh;
    }

    public String getEn() {
        return en;
    }

    public void setEn(String en) {
        this.en = en;
    }
}
