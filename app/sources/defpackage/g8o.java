package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.media3.datasource.HttpDataSource$HttpDataSourceException;
import ch.qos.logback.classic.Level;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g8o {
    public final Context a;
    public final io6 b;
    public final to6 c;
    public tbw d;
    public ct3 e;

    public g8o(Context context, io6 io6Var, to6 to6Var) {
        this.a = context;
        this.b = io6Var;
        this.c = to6Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object a(String str, yk6 yk6Var) {
        b8o b8oVar;
        if (yk6Var instanceof b8o) {
            b8oVar = (b8o) yk6Var;
            int i = b8oVar.j;
            if ((i & Level.ALL_INT) != 0) {
                b8oVar.j = i - Level.ALL_INT;
            } else {
                b8oVar = new b8o(this, yk6Var);
            }
        } else {
            b8oVar = new b8o(this, yk6Var);
        }
        b8o b8oVar2 = b8oVar;
        Object obj = b8oVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = b8oVar2.j;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                j98 j98Var = new j98(Uri.parse(str), 0L, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 0);
                j23 j23Var = new j23(str, (byte) 4);
                io6 io6Var = this.b;
                qcm qcmVar = new qcm((Object) this, (Object) j98Var, (Object) j23Var, (Continuation) null, (byte) 16);
                b8oVar2.j = 1;
                if (ln1.K0(io6Var, qcmVar, b8oVar2) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
        } catch (HttpDataSource$HttpDataSourceException unused) {
            y.c("EducationVideoCache", "Remote resource unavailable", true);
        } catch (IOException e) {
            y.b("EducationVideoCache", "Other file access error", e);
        } catch (IllegalStateException e2) {
            y.b("EducationVideoCache", "Error caching video", e2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object b(yk6 yk6Var) {
        c8o c8oVar;
        ct3 ct3Var;
        dm8 dm8Var;
        pt3 pt3Var = pt3.c;
        if (yk6Var instanceof c8o) {
            c8oVar = (c8o) yk6Var;
            int i = c8oVar.l;
            if ((i & Level.ALL_INT) != 0) {
                c8oVar.l = i - Level.ALL_INT;
            } else {
                c8oVar = new c8o(this, yk6Var);
            }
        } else {
            c8oVar = new c8o(this, yk6Var);
        }
        Object obj = c8oVar.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = c8oVar.l;
        if (i2 == 0) {
            hzg.W(obj);
            ct3 ct3Var2 = this.e;
            if (ct3Var2 != null) {
                return ct3Var2;
            }
            dm8 dm8Var2 = new dm8(this.a, new nn8());
            ct3 ct3Var3 = new ct3();
            ct3Var3.b = new cwc();
            ct3Var3.c = pt3Var;
            c8oVar.h = dm8Var2;
            c8oVar.i = ct3Var3;
            c8oVar.l = 1;
            Object objD = d(c8oVar);
            if (objD == obj2) {
                return obj2;
            }
            ct3Var = ct3Var3;
            obj = objD;
            dm8Var = dm8Var2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ct3Var = c8oVar.i;
            dm8Var = c8oVar.h;
            hzg.W(obj);
        }
        ct3Var.a = (tbw) obj;
        ct3Var.d = dm8Var;
        ct3Var.c = pt3Var;
        ct3Var.e = (byte) 2;
        this.e = ct3Var;
        return ct3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object c(String str, yk6 yk6Var) {
        d8o d8oVar;
        hqk hqkVar;
        if (yk6Var instanceof d8o) {
            d8oVar = (d8o) yk6Var;
            int i = d8oVar.k;
            if ((i & Level.ALL_INT) != 0) {
                d8oVar.k = i - Level.ALL_INT;
            } else {
                d8oVar = new d8o(this, yk6Var);
            }
        } else {
            d8oVar = new d8o(this, yk6Var);
        }
        Object objB = d8oVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = d8oVar.k;
        if (i2 == 0) {
            hzg.W(objB);
            int i3 = hqk.g;
            s5d s5dVar = new s5d((byte) 1);
            ofg ofgVar = sfg.c;
            cqs cqsVar = cqs.f;
            List list = Collections.EMPTY_LIST;
            ofg ofgVar2 = sfg.c;
            cqs cqsVar2 = cqs.f;
            cqk cqkVar = new cqk();
            fqk fqkVar = fqk.a;
            Uri uri = str != null ? Uri.parse(str) : null;
            hqk hqkVar2 = new hqk("", new bqk(s5dVar), uri != null ? new eqk(uri, null, null, list, cqsVar2, -9223372036854775807L) : null, new dqk(cqkVar), pqk.C, fqkVar);
            d8oVar.h = hqkVar2;
            d8oVar.k = 1;
            objB = b(d8oVar);
            if (objB == obj) {
                return obj;
            }
            hqkVar = hqkVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hqk hqkVar3 = d8oVar.h;
            hzg.W(objB);
            hqkVar = hqkVar3;
        }
        a98 a98Var = (a98) objB;
        wco wcoVar = new wco(new zm8(), HttpConstants.CR);
        pv5 pv5Var = new pv5();
        hqkVar.b.getClass();
        hqkVar.b.getClass();
        hqkVar.b.getClass();
        return new wir(hqkVar, a98Var, wcoVar, nt9.a, pv5Var, ByteChannelKt.CHANNEL_MAX_SIZE, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0073, code lost:
    
        if (r10 == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.yk6 r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof defpackage.f8o
            if (r0 == 0) goto L13
            r0 = r10
            f8o r0 = (defpackage.f8o) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            f8o r0 = new f8o
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 0
            r4 = 0
            io6 r5 = r9.b
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L3a
            if (r2 == r7) goto L34
            if (r2 != r6) goto L2e
            defpackage.hzg.W(r10)
            goto L76
        L2e:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r4
        L34:
            defpackage.hzg.W(r10)     // Catch: java.lang.IllegalStateException -> L38
            goto L4f
        L38:
            r10 = move-exception
            goto L52
        L3a:
            defpackage.hzg.W(r10)
            r0.j = r7     // Catch: java.lang.IllegalStateException -> L38
            tbw r10 = r9.d     // Catch: java.lang.IllegalStateException -> L38
            if (r10 != 0) goto L4c
            e8o r10 = new e8o     // Catch: java.lang.IllegalStateException -> L38
            r10.<init>(r9, r4, r3)     // Catch: java.lang.IllegalStateException -> L38
            java.lang.Object r10 = defpackage.ln1.K0(r5, r10, r0)     // Catch: java.lang.IllegalStateException -> L38
        L4c:
            if (r10 != r1) goto L4f
            goto L75
        L4f:
            tbw r10 = (defpackage.tbw) r10     // Catch: java.lang.IllegalStateException -> L38
            return r10
        L52:
            java.lang.String r2 = "EducationVideoCache"
            java.lang.String r8 = "Cache is locked, attempting release"
            defpackage.y.b(r2, r8, r10)
            e8o r10 = new e8o
            r10.<init>(r9, r4, r7)
            to6 r2 = r9.c
            defpackage.ln1.f0(r2, r5, r4, r10, r6)
            r0.j = r6
            tbw r10 = r9.d
            if (r10 != 0) goto L73
            e8o r10 = new e8o
            r10.<init>(r9, r4, r3)
            java.lang.Object r9 = defpackage.ln1.K0(r5, r10, r0)
            r10 = r9
        L73:
            if (r10 != r1) goto L76
        L75:
            return r1
        L76:
            tbw r10 = (defpackage.tbw) r10
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g8o.d(yk6):java.lang.Object");
    }
}
