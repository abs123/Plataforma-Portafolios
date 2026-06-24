/*
 * Decompiled with CFR 0.151.
 */
package com.pro.pap.mercados.entity;

public class Permission {
    boolean hasInsert;
    boolean hasDelete;
    boolean hasSelect;
    boolean hasUpdate;
    String URL;

    public Permission(String URL2, boolean hasInsert, boolean hasDelete, boolean hasUpdate, boolean hasSelect) {
        this.URL = URL2;
        this.hasInsert = hasInsert;
        this.hasDelete = hasDelete;
        this.hasUpdate = hasUpdate;
        this.hasSelect = hasSelect;
    }

    public boolean isHasInsert() {
        return this.hasInsert;
    }

    public void setHasInsert(boolean hasInsert) {
        this.hasInsert = hasInsert;
    }

    public boolean isHasDelete() {
        return this.hasDelete;
    }

    public void setHasDelete(boolean hasDelete) {
        this.hasDelete = hasDelete;
    }

    public boolean isHasSelect() {
        return this.hasSelect;
    }

    public void setHasSelect(boolean hasSelect) {
        this.hasSelect = hasSelect;
    }

    public boolean isHasUpdate() {
        return this.hasUpdate;
    }

    public void setHasUpdate(boolean hasUpdate) {
        this.hasUpdate = hasUpdate;
    }

    public String getURL() {
        return this.URL;
    }

    public void setURL(String uRL) {
        this.URL = uRL;
    }
}

