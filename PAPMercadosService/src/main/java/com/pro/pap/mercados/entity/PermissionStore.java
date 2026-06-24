/*
 * Decompiled with CFR 0.151.
 */
package com.pro.pap.mercados.entity;

import java.util.Hashtable;

public class PermissionStore {
    private Hashtable Permissions = new Hashtable();

    public Permission getPermission(String URL2) {
        if (this.Permissions.containsKey(URL2)) {
            return (Permission)this.Permissions.get(URL2);
        }
        return null;
    }

    public boolean setPermission(String URL2, boolean select, boolean update, boolean insert, boolean delete) {
        Permission p = new Permission(URL2, insert, delete, update, select);
        if (this.Permissions.containsKey(URL2)) {
            this.Permissions.remove(URL2);
        }
        this.Permissions.put(URL2, p);
        return true;
    }
}

