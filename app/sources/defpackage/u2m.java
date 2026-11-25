package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u2m {
    public final yif a;
    public final bte b;
    public final dte c;
    public final j6b d;
    public final xmx e;

    public u2m(yif yifVar, bte bteVar, dte dteVar, j6b j6bVar, xmx xmxVar) {
        yifVar.getClass();
        bteVar.getClass();
        dteVar.getClass();
        j6bVar.getClass();
        xmxVar.getClass();
        this.a = yifVar;
        this.b = bteVar;
        this.c = dteVar;
        this.d = j6bVar;
        this.e = xmxVar;
    }

    public final Object a(f3r f3rVar, nnx nnxVar, t2m t2mVar) {
        y2r y2rVar;
        boolean zF = Intrinsics.f(nnxVar, lnx.INSTANCE);
        bpy bpyVarB = sz6.b(nnxVar);
        if (f3rVar != null) {
            if (f3rVar instanceof b3r) {
                b3r b3rVar = (b3r) f3rVar;
                y2rVar = zF ? b3rVar.b : b3rVar.a;
            } else if (f3rVar instanceof e3r) {
                y2rVar = ((e3r) f3rVar).a;
            }
            return nw4.A(y2rVar, this.e, new hsk(1, sz6.a, sz6.class, "getPrimaryButtonText", "getPrimaryButtonText(Lcom/qazaqtour/infra/purchases/domain/subscription/QazaqTourSubscription;)Lcom/qazaqtour/denali/core/resourceful/TextUnresolved;", 0, (byte) 5), new ibc(bpyVarB, new bpy(R.string.mod_upsell_primary_button_trial_offer)), t2mVar);
        }
        return bpyVarB;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00af A[PHI: r2 r12 r13
  0x00af: PHI (r2v5 f3r) = (r2v4 f3r), (r2v7 f3r) binds: [B:30:0x00ac, B:19:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x00af: PHI (r12v6 nnx) = (r12v5 nnx), (r12v12 nnx) binds: [B:30:0x00ac, B:19:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x00af: PHI (r13v3 maw) = (r13v2 maw), (r13v10 maw) binds: [B:30:0x00ac, B:19:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00da  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:55:0x010a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ef, code lost:
    
        if (r14 == r1) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.f3r r12, defpackage.maw r13, defpackage.yk6 r14) {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u2m.b(f3r, maw, yk6):java.lang.Object");
    }
}
