package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import com.qazaqtour.infra.map.data.offline.DatabaseOfflineTileCache;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qty implements ya30 {
    public final Context a;
    public final String b;
    public final ofy c;
    public final String d;
    public final v93 e;
    public final String f;

    public qty(Context context, String str, ofy ofyVar) {
        str.getClass();
        ofyVar.getClass();
        this.a = context;
        this.b = str;
        this.c = ofyVar;
        this.d = "OTCDatabase-".concat(sdx.K(10, str));
        this.e = v93.r(Boolean.FALSE);
        this.f = str;
        g();
    }

    public final zd5 a(final long j, final String str) {
        return new zd5(new rew(new Callable() { // from class: jty
            @Override // java.util.concurrent.Callable
            public final Object call() throws q2 {
                qty qtyVar = this.b;
                if (!uq50.p(qtyVar.e)) {
                    throw new q2((byte) 10);
                }
                bvt bvtVar = qtyVar.d().z().a;
                long j2 = j;
                List list = (List) khg.x0(bvtVar, true, false, new n9(j2, (byte) 17));
                String str2 = qtyVar.d;
                String str3 = str;
                StringBuilder sbS = rr4.s(j2, "Deleting download for ", " -> ", str3);
                sbS.append(", found ");
                sbS.append(list);
                y.a(str2, sbS.toString());
                if (str3 == null) {
                    return list;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (c.n(((s0k) obj).c, str3, true)) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        }, (byte) 1), new s3x(new lqw((Object) this, (byte) 15), (byte) 14), (byte) 2);
    }

    public final dgd b() throws q2 {
        if (!uq50.p(this.e)) {
            throw new q2((byte) 10);
        }
        l58 l58VarA = d().A();
        return mwr.F(l58VarA.a, false, new String[]{"MAP_LAYER_DOWNLOAD_BUNDLE"}, new tt7(l58VarA, (byte) 16));
    }

    public final dgd c() throws q2 {
        if (uq50.p(this.e)) {
            return mwr.F(d().z().a, false, new String[]{"MAP_LAYER_DOWNLOAD"}, new tt7((byte) 20));
        }
        throw new q2((byte) 10);
    }

    public final DatabaseOfflineTileCache d() {
        Object obj = DatabaseOfflineTileCache.l;
        return j740.G(this.a, this.b, this.c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(long j, yk6 yk6Var) {
        nty ntyVar;
        if (yk6Var instanceof nty) {
            ntyVar = (nty) yk6Var;
            int i = ntyVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ntyVar.j = i - Level.ALL_INT;
            } else {
                ntyVar = new nty(this, yk6Var);
            }
        } else {
            ntyVar = new nty(this, yk6Var);
        }
        Object objN = ntyVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ntyVar.j;
        if (i2 == 0) {
            hzg.W(objN);
            gfw gfwVarF = f(j);
            ntyVar.j = 1;
            objN = p45.n(gfwVarF, ntyVar);
            if (objN == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objN);
        }
        objN.getClass();
        return objN;
    }

    public final gfw f(long j) {
        byte b = 1;
        return new xe5(new rew(new hty(this, j, (byte) 2), b), new ity(this), null, b).l(tvu.d);
    }

    public final void g() {
        hvp hvpVar = new hvp(this.d, "initialize - " + this.b + ", Hash: " + hashCode());
        this.e.g(Boolean.FALSE);
        byte b = 9;
        cn1.i0(new zd5(new rew(new qq5(this, hvpVar, (byte) 4), (byte) 1), new o6s(new f3v(hvpVar, b), b), (byte) 2).k(tvu.d), new m79(1, this, qty.class, "handleErrorInitializing", "handleErrorInitializing(Ljava/lang/Throwable;)V", 0, (byte) 9), vuh.n);
    }

    public final zd5 h(List list) {
        list.getClass();
        return new zd5(new bfw(ddw.f(list), new o6s(new ftu((byte) 25), (byte) 10), (byte) 1), new o6s(new um2(this, list, (byte) 19), (byte) 11), (byte) 2);
    }
}
