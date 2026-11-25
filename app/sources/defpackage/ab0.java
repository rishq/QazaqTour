package defpackage;

import ch.qos.logback.classic.Level;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ab0 {
    public final opv a;
    public final wvh b;
    public final io6 c;
    public final ofy d;
    public final rt60 e;
    public final to6 f;
    public xm8 g;
    public final oil h;
    public final oil i;
    public final LinkedHashSet j;
    public mag k;

    public ab0(opv opvVar, wvh wvhVar, io6 io6Var, ofy ofyVar, rt60 rt60Var, to6 to6Var, ofj ofjVar) {
        wvhVar.getClass();
        io6Var.getClass();
        ofyVar.getClass();
        to6Var.getClass();
        this.a = opvVar;
        this.b = wvhVar;
        this.c = io6Var;
        this.d = ofyVar;
        this.e = rt60Var;
        this.f = to6Var;
        this.h = uq50.f();
        this.i = uq50.f();
        this.j = new LinkedHashSet();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002d, B:29:0x0067, B:31:0x006f, B:37:0x007b, B:41:0x0083, B:42:0x0086, B:32:0x0073, B:33:0x0076), top: B:45:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0073 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002d, B:29:0x0067, B:31:0x006f, B:37:0x007b, B:41:0x0083, B:42:0x0086, B:32:0x0073, B:33:0x0076), top: B:45:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083 A[Catch: all -> 0x0031, TRY_ENTER, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002d, B:29:0x0067, B:31:0x006f, B:37:0x007b, B:41:0x0083, B:42:0x0086, B:32:0x0073, B:33:0x0076), top: B:45:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        za0 za0Var;
        mil milVar;
        mil milVar2;
        ab0 ab0Var;
        xm8 xm8Var;
        xm8 xm8Var2;
        if (yk6Var instanceof za0) {
            za0Var = (za0) yk6Var;
            int i = za0Var.l;
            if ((i & Level.ALL_INT) != 0) {
                za0Var.l = i - Level.ALL_INT;
            } else {
                za0Var = new za0(this, yk6Var);
            }
        } else {
            za0Var = new za0(this, yk6Var);
        }
        Object obj = za0Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = za0Var.l;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                milVar = this.h;
                za0Var.h = milVar;
                za0Var.l = 1;
                if (milVar.a(za0Var) != vo6Var) {
                }
                return vo6Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ab0Var = za0Var.i;
                milVar2 = za0Var.h;
                try {
                    hzg.W(obj);
                    ab0Var.g = (xm8) obj;
                    xm8Var2 = this.g;
                    if (xm8Var2 != null) {
                        Intrinsics.l("experimentClient");
                        throw null;
                    }
                    ut3.S0(xm8Var2);
                    xm8Var = this.g;
                    if (xm8Var != null) {
                        milVar2.c(null);
                        return xm8Var;
                    }
                    Intrinsics.l("experimentClient");
                    throw null;
                } catch (Throwable th) {
                    th = th;
                    milVar2.c(null);
                    throw th;
                }
            }
            mil milVar3 = za0Var.h;
            hzg.W(obj);
            milVar = milVar3;
            if (this.g == null) {
                opv opvVar = this.a;
                za0Var.h = milVar;
                za0Var.i = this;
                za0Var.l = 2;
                Object objA = opvVar.a(za0Var);
                if (objA != vo6Var) {
                    milVar2 = milVar;
                    obj = objA;
                    ab0Var = this;
                    ab0Var.g = (xm8) obj;
                    xm8Var2 = this.g;
                    if (xm8Var2 != null) {
                        Intrinsics.l("experimentClient");
                        throw null;
                    }
                    ut3.S0(xm8Var2);
                }
                return vo6Var;
            }
            milVar2 = milVar;
            xm8Var = this.g;
            if (xm8Var != null) {
                milVar2.c(null);
                return xm8Var;
            }
            Intrinsics.l("experimentClient");
            throw null;
        } catch (Throwable th2) {
            th = th2;
            milVar2 = milVar;
            milVar2.c(null);
            throw th;
        }
    }
}
