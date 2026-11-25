package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.invalid.localmunity.service.privacy.a;
import com.alltrails.cmty.saving.ui.SaveToListItem;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ts {
    public final ofy a;
    public final w120 b;
    public final o220 c;
    public final ky10 d;
    public final iu e;
    public final hz0 f;

    public ts(ofy ofyVar, w120 w120Var, o220 o220Var, ky10 ky10Var, iu iuVar, hz0 hz0Var) {
        ofyVar.getClass();
        o220Var.getClass();
        ky10Var.getClass();
        hz0Var.getClass();
        this.a = ofyVar;
        this.b = w120Var;
        this.c = o220Var;
        this.d = ky10Var;
        this.e = iuVar;
        this.f = hz0Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00d4, code lost:
    
        if (r22.d.b(r3, r10) == r2) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.ciu r23, com.alltrails.cmty.saving.ui.SaveToListItem r24, defpackage.j020 r25, defpackage.yk6 r26) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ts.a(ciu, com.alltrails.cmty.saving.ui.SaveToListItem, j020, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(SaveToListItem saveToListItem, j020 j020Var, yk6 yk6Var) {
        ss ssVar;
        boolean z;
        if (yk6Var instanceof ss) {
            ssVar = (ss) yk6Var;
            int i = ssVar.k;
            if ((i & Level.ALL_INT) != 0) {
                ssVar.k = i - Level.ALL_INT;
            } else {
                ssVar = new ss(this, yk6Var);
            }
        } else {
            ssVar = new ss(this, yk6Var);
        }
        Object objD = ssVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = ssVar.k;
        boolean zEquals = true;
        if (i2 == 0) {
            hzg.W(objD);
            boolean zG = j020Var.g();
            long b = saveToListItem.getB();
            x120 c = saveToListItem.getC();
            ssVar.h = zG;
            ssVar.k = 1;
            objD = this.b.d(b, c);
            if (objD == obj) {
                return obj;
            }
            z = zG;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = ssVar.h;
            hzg.W(objD);
        }
        a aVar = (a) objD;
        if (!(aVar instanceof a.c)) {
            zEquals = false;
        } else if (z) {
            zEquals = aVar.equals(a.Companion.getPUBLIC());
        }
        return Boolean.valueOf(zEquals);
    }
}
