package defpackage;

import java.io.File;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mqh {
    public final op6 a;
    public Future b;
    public Boolean c;

    public mqh(op6 op6Var) {
        this.a = op6Var;
    }

    public final boolean a() {
        Boolean bool = this.c;
        if (bool != null) {
            return bool.booleanValue();
        }
        Future future = this.b;
        Boolean bool2 = null;
        if (future != null) {
            try {
                bool2 = (Boolean) future.get(2L, TimeUnit.SECONDS);
            } catch (Throwable unused) {
            }
        }
        return bool2 != null ? bool2.booleanValue() : b();
    }

    public final boolean b() {
        Boolean boolValueOf;
        boolean zDelete;
        boolean zBooleanValue;
        op6 op6Var = this.a;
        synchronized (op6Var.c) {
            try {
                synchronized (op6Var.c) {
                    Boolean boolValueOf2 = null;
                    try {
                        boolValueOf = Boolean.valueOf(((File) op6Var.b.getValue()).exists());
                    } catch (SecurityException unused) {
                        boolValueOf = null;
                    }
                    zDelete = false;
                    if (boolValueOf != null) {
                        zBooleanValue = boolValueOf.booleanValue();
                    } else {
                        try {
                            boolValueOf2 = Boolean.valueOf(((File) op6Var.b.getValue()).exists());
                        } catch (SecurityException unused2) {
                        }
                        zBooleanValue = boolValueOf2 != null ? boolValueOf2.booleanValue() : false;
                    }
                }
                synchronized (op6Var.c) {
                    if (((File) op6Var.b.getValue()).exists()) {
                        try {
                            zDelete = ((File) op6Var.b.getValue()).delete();
                        } catch (SecurityException unused3) {
                        }
                        if (!zDelete) {
                            try {
                                ((File) op6Var.b.getValue()).delete();
                            } catch (SecurityException unused4) {
                            }
                        }
                    }
                    Unit unit = Unit.a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c = Boolean.valueOf(zBooleanValue);
        return zBooleanValue;
    }
}
