package com.typesafe.config;

import defpackage.d6e;
import defpackage.ecw;
import defpackage.h2;
import defpackage.ns5;
import defpackage.u;
import defpackage.wmv;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ConfigException extends RuntimeException implements Serializable {
    public final transient ecw b;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class BugOrBroken extends ConfigException {
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class Generic extends ConfigException {
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class IO extends ConfigException {
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class Missing extends ConfigException {
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class NotResolved extends BugOrBroken {
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class Null extends Missing {
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class Parse extends ConfigException {
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class WrongType extends ConfigException {
        public WrongType(ecw ecwVar, String str, String str2, String str3) {
            super(ecwVar, str + " has type " + str3 + " rather than " + str2, null);
        }
    }

    public ConfigException(ns5 ns5Var, String str, Throwable th) {
        StringBuilder sb = new StringBuilder();
        ecw ecwVar = (ecw) ns5Var;
        sb.append(ecwVar.b());
        sb.append(": ");
        sb.append(str);
        super(sb.toString(), th);
        this.b = ecwVar;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        ecw ecwVarR = wmv.R(objectInputStream, null);
        try {
            Field declaredField = ConfigException.class.getDeclaredField("origin");
            declaredField.setAccessible(true);
            try {
                declaredField.set(this, ecwVarR);
            } catch (IllegalAccessException e) {
                throw new IOException("unable to set origin field", e);
            } catch (IllegalArgumentException e2) {
                throw new IOException("unable to set origin field", e2);
            }
        } catch (NoSuchFieldException e3) {
            throw new IOException("ConfigException has no origin field?", e3);
        } catch (SecurityException e4) {
            throw new IOException("unable to fill out origin field in ConfigException", e4);
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        wmv.U(new DataOutputStream(objectOutputStream), this.b, null);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class UnresolvedSubstitution extends Parse {
        public final String c;

        public UnresolvedSubstitution(ns5 ns5Var, String str, h2 h2Var) {
            super(ns5Var, "Could not resolve substitution to a value: ".concat(str), h2Var);
            this.c = str;
        }

        public UnresolvedSubstitution(UnresolvedSubstitution unresolvedSubstitution, ns5 ns5Var, String str) {
            super(ns5Var, str, unresolvedSubstitution);
            this.c = unresolvedSubstitution.c;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class BadPath extends ConfigException {
        public BadPath(ns5 ns5Var, String str, String str2) {
            super(ns5Var, str != null ? u.j("Invalid path '", str, "': ", str2) : str2, null);
        }

        public BadPath(String str) {
            super(d6e.B("Invalid path '", str, "': Environment variable contains an un-mapped number of underscores."), null);
        }
    }

    public ConfigException(String str, Throwable th) {
        super(str, th);
        this.b = null;
    }
}
