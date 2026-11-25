package defpackage;

import com.alltrails.alltrails.ui.homepage.c;
import com.alltrails.model.filter.FilterKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pub {
    public final q3c a;
    public final hvb b;
    public final c c;
    public final tbb d;
    public final iek e;
    public final ghb f;
    public final ybb g;
    public final acb h;
    public final zbb i;
    public final adb j;
    public final adb k;

    public pub(q3c q3cVar, hvb hvbVar, c cVar, tbb tbbVar, iek iekVar, ghb ghbVar, ybb ybbVar, acb acbVar, zbb zbbVar, adb adbVar, adb adbVar2) {
        q3cVar.getClass();
        hvbVar.getClass();
        cVar.getClass();
        tbbVar.getClass();
        iekVar.getClass();
        ghbVar.getClass();
        this.a = q3cVar;
        this.b = hvbVar;
        this.c = cVar;
        this.d = tbbVar;
        this.e = iekVar;
        this.f = ghbVar;
        this.g = ybbVar;
        this.h = acbVar;
        this.i = zbbVar;
        this.j = adbVar;
        this.k = adbVar2;
    }

    public final void a(boolean z) {
        q3c q3cVar = this.a;
        q3cVar.t2();
        q3cVar.Y1 = z;
        this.i.invoke(Boolean.valueOf(!z), new p37(this, (byte) 27));
        ghb ghbVar = this.f;
        if (z) {
            ghbVar.b(yhb.MoreMap);
        } else {
            ghbVar.b(yhb.MapFullBleed);
        }
        this.j.invoke(Boolean.valueOf(z));
        hvb hvbVar = this.b;
        hvbVar.getClass();
        ln1.f0(a930.G(hvbVar), null, null, new a10((Object) hvbVar, z, (Continuation) null, (byte) 5), 3);
        if (FilterKt.isDistanceAwayApplied(((dab) q3cVar.k).d()) || psg.U(q3cVar.J1)) {
            return;
        }
        fek fekVar = (fek) this.e.a.getValue();
        int i = fekVar.a;
        eek eekVar = fekVar.b;
        rie rieVar = (rie) this.g.invoke(new eek(eekVar.a + i, eekVar.b + i, eekVar.c + i, eekVar.d + i));
        if (rieVar != null) {
            qt8 qt8Var = (qt8) this.h.invoke();
            ((dab) this.d).i(rieVar, qt8Var != null ? qt8Var.a : 0.0d, true, false, null, null);
        }
    }

    public final void b(f7w f7wVar, boolean z) {
        f7wVar.getClass();
        hvb hvbVar = this.b;
        if (((s5w) hvbVar.n.b.getValue()).a.a != f7wVar) {
            if (z || !this.c.D6()) {
                hvbVar.E6(f7wVar);
            }
        }
    }
}
