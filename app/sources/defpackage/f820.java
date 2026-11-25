package defpackage;

import android.graphics.Bitmap;
import io.ktor.http.LinkHeader;
import java.util.LinkedHashSet;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f820 extends v4e implements Function1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f820(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        byte b = 1;
        Object[] objArr = 0;
        Continuation continuation = null;
        switch (this.b) {
            case 0:
                aa9.a(((v820) this.receiver).n, ((Boolean) obj).booleanValue());
                return Unit.a;
            case 1:
                ve20 ve20Var = (ve20) obj;
                ve20Var.getClass();
                xe20 xe20Var = (xe20) this.receiver;
                wk3 wk3Var = (wk3) xe20Var.e.c;
                if (ve20Var.equals(ue20.a)) {
                    ln1.f0(a930.G(xe20Var), null, null, new we20(xe20Var, continuation, objArr == true ? 1 : 0), 3);
                } else if (ve20Var.equals(se20.a)) {
                    ln1.f0(a930.G(xe20Var), null, null, new we20(xe20Var, continuation, b), 3);
                } else if (ve20Var.equals(te20.a)) {
                    vs00.a();
                } else if (ve20Var.equals(qe20.a)) {
                    ((xk3) wk3Var).a("User_Lifeline_Check_In_Event", sjk.e(new Pair(LinkHeader.Parameters.Title, "Jane"), new Pair("description", "is checking in")));
                } else {
                    if (!ve20Var.equals(re20.a)) {
                        k530.a();
                        return null;
                    }
                    ((xk3) wk3Var).a("User_Lifeline_Cheer_Event", sjk.e(new Pair(LinkHeader.Parameters.Title, "Jane"), new Pair("description", "cheered you on")));
                }
                return Unit.a;
            case 2:
                cow cowVar = (cow) obj;
                cowVar.getClass();
                rp20 rp20Var = (rp20) this.receiver;
                rp20Var.getClass();
                hvo.r(rp20Var, null, new tc00(cowVar, (byte) 26), 3);
                return Unit.a;
            case 3:
                nxu nxuVar = (nxu) obj;
                nxuVar.getClass();
                rp20 rp20Var2 = (rp20) this.receiver;
                bp2 bp2Var = ((zs5) rp20Var2.i.a).j;
                xp30 xp30Var = bp2Var.a;
                mys mysVar = bp2Var.b;
                Boolean boolB = xp30Var.B(mysVar != null ? mysVar.A : null);
                if (boolB != null ? boolB.booleanValue() : false) {
                    hvo.r(rp20Var2, null, new tc00(nxuVar, (byte) 27), 3);
                }
                return Unit.a;
            case 4:
                String str = (String) obj;
                str.getClass();
                ((nr20) this.receiver).m2(str);
                return Unit.a;
            case 5:
                String str2 = (String) obj;
                str2.getClass();
                ((nr20) this.receiver).N3(str2);
                return Unit.a;
            case 6:
                ((nr20) this.receiver).A3(((Boolean) obj).booleanValue());
                return Unit.a;
            case 7:
                eso esoVar = (eso) obj;
                esoVar.getClass();
                ((lf7) this.receiver).h2(esoVar);
                return Unit.a;
            case 8:
                q2w q2wVar = (q2w) obj;
                q2wVar.getClass();
                hd30 hd30Var = (hd30) this.receiver;
                e6x e6xVar = hd30Var.e;
                if (q2wVar instanceof n2w) {
                    do {
                        value4 = e6xVar.getValue();
                    } while (!e6xVar.k(value4, k3w.b((k3w) value4, false, null, null, 191)));
                    tnt tntVar = hd30Var.d;
                    ln1.f0((mr4) tntVar.b, null, null, new myv(tntVar, continuation, b), 3);
                } else if (q2wVar instanceof p2w) {
                    do {
                        value3 = e6xVar.getValue();
                    } while (!e6xVar.k(value3, k3w.b((k3w) value3, false, null, null, 191)));
                } else if (q2wVar instanceof g2w) {
                    g2w g2wVar = (g2w) q2wVar;
                    vyv vyvVar = g2wVar.a;
                    int i = g2wVar.b;
                    if (!vyvVar.equals(oyv.e)) {
                        do {
                            value2 = e6xVar.getValue();
                        } while (!e6xVar.k(value2, k3w.b((k3w) value2, true, new fyv(i, vyvVar), null, 207)));
                    }
                } else if (q2wVar instanceof h2w) {
                    h2w h2wVar = (h2w) q2wVar;
                    fyv fyvVar = h2wVar.a;
                    Bitmap bitmap = h2wVar.b;
                    if (Intrinsics.f(((k3w) hd30Var.f.b.getValue()).f, fyvVar)) {
                        do {
                            value = e6xVar.getValue();
                        } while (!e6xVar.k(value, k3w.b((k3w) value, false, null, null, 223)));
                        hd30Var.d.q(fyvVar.b, bitmap, gyv.Recap, false, new js10(0, hd30Var, hd30.class, "onAssetShareFinished", "onAssetShareFinished()V", 0, (byte) 29));
                    }
                }
                return Unit.a;
            case 9:
                rc30 rc30Var = (rc30) obj;
                rc30Var.getClass();
                ge30 ge30Var = (ge30) this.receiver;
                LinkedHashSet linkedHashSet = ge30Var.i;
                if (rc30Var instanceof oc30) {
                    ge30Var.j = ((oc30) rc30Var).a;
                } else if (rc30Var instanceof pc30) {
                    linkedHashSet.add(new qd30(((pc30) rc30Var).a));
                } else {
                    if (!(rc30Var instanceof qc30)) {
                        k530.a();
                        return null;
                    }
                    ge30Var.g.e(((ke30) ge30Var.k.b.getValue()).a(), linkedHashSet.size(), mhq.Completed);
                }
                return Unit.a;
            case 10:
                return Boolean.valueOf(((z2s) this.receiver).e(((z1o) obj).a));
            case 11:
                return Boolean.valueOf(((z2s) this.receiver).e(((z1o) obj).a));
            case 12:
                String str3 = (String) obj;
                str3.getClass();
                tg30 tg30Var = (tg30) this.receiver;
                tg30Var.getClass();
                si30 si30Var = si30.a;
                si30.c("[ScreenshotRecorder] Capture cut short by the main thread threshold", ezw.WARNING, 0, 4);
                e6x e6xVar2 = tg30Var.s;
                Boolean bool = Boolean.TRUE;
                e6xVar2.getClass();
                e6xVar2.m(null, bool);
                rg30 rg30Var = rg30.f;
                iyu.j(ni30.MAIN_THREAD_THRESHOLD_EXCEEDED, str3);
                return Unit.a;
            case 13:
                String str4 = (String) obj;
                str4.getClass();
                ((gk30) this.receiver).getClass();
                rg30 rg30Var2 = rg30.f;
                iyu.j(ni30.MAIN_THREAD_THRESHOLD_EXCEEDED, str4);
                return Unit.a;
            default:
                Throwable th = (Throwable) obj;
                th.getClass();
                ((zk30) this.receiver).e(th);
                return Unit.a;
        }
    }
}
