package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.qazaqtour.invalid.localmunity.service.privacy.a;
import com.qazaqtour.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z6r extends bl20 {
    public final x6r c;
    public final k8r d;
    public final vyx e;
    public final ofy f;
    public final io6 g;
    public final e6x h;
    public final g1s i;
    public a j;
    public final cl20 k;
    public final eh4 l;

    public z6r(x6r x6rVar, k8r k8rVar, vyx vyxVar, ofy ofyVar, io6 io6Var) {
        x6rVar.getClass();
        k8rVar.getClass();
        vyxVar.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.c = x6rVar;
        this.d = k8rVar;
        this.e = vyxVar;
        this.f = ofyVar;
        this.g = io6Var;
        e6x e6xVarO = al6.O(x7r.d);
        this.h = e6xVarO;
        this.i = oo3.s(e6xVarO);
        this.j = a.d.INSTANCE;
        cl20 cl20Var = new cl20(this);
        this.k = cl20Var;
        this.l = j740.S(cl20Var.c);
    }

    public final eh4 B6() {
        return this.l;
    }

    public final g1s C6() {
        return this.i;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object D6(PrivacyPreferenceType privacyPreferenceType, a aVar, Long l, yk6 yk6Var) throws Throwable {
        y6r y6rVar;
        PrivacyPreferenceType privacyPreferenceType2;
        a aVar2;
        Long l2;
        Object value;
        Object fctVar;
        Object value2;
        Object value3;
        if (yk6Var instanceof y6r) {
            y6rVar = (y6r) yk6Var;
            int i = y6rVar.m;
            if ((i & Level.ALL_INT) != 0) {
                y6rVar.m = i - Level.ALL_INT;
            } else {
                y6rVar = new y6r(this, yk6Var);
            }
        } else {
            y6rVar = new y6r(this, yk6Var);
        }
        y6r y6rVar2 = y6rVar;
        Object obj = y6rVar2.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = y6rVar2.m;
        e6x e6xVar = this.h;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            try {
                ect ectVar = gct.c;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, x7r.a((x7r) value, null, null, true, 3)));
                privacyPreferenceType2 = privacyPreferenceType;
                aVar2 = aVar;
                try {
                    tqg tqgVar = new tqg(this, privacyPreferenceType2, aVar2, continuation, (byte) 18);
                    try {
                        y6rVar2.h = privacyPreferenceType2;
                        aVar2 = aVar;
                        y6rVar2.i = aVar2;
                        l2 = l;
                        try {
                            y6rVar2.j = l2;
                            y6rVar2.m = 1;
                            if (isi.Y(10000L, tqgVar, y6rVar2) == vo6Var) {
                                return vo6Var;
                            }
                            fctVar = Unit.a;
                            ect ectVar2 = gct.c;
                        } catch (Throwable th) {
                            th = th;
                            ect ectVar3 = gct.c;
                            fctVar = new fct(th);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2 = aVar;
                        l2 = l;
                        ect ectVar4 = gct.c;
                        fctVar = new fct(th);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    l2 = l;
                    ect ectVar5 = gct.c;
                    fctVar = new fct(th);
                }
            } catch (Throwable th4) {
                th = th4;
                privacyPreferenceType2 = privacyPreferenceType;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Long l3 = y6rVar2.j;
            aVar2 = y6rVar2.i;
            PrivacyPreferenceType privacyPreferenceType3 = y6rVar2.h;
            try {
                hzg.W(obj);
                l2 = l3;
                privacyPreferenceType2 = privacyPreferenceType3;
                fctVar = Unit.a;
                ect ectVar6 = gct.c;
            } catch (Throwable th5) {
                th = th5;
                l2 = l3;
                privacyPreferenceType2 = privacyPreferenceType3;
                ect ectVar7 = gct.c;
                fctVar = new fct(th);
            }
        }
        Long l4 = l2;
        Throwable thB = gct.b(fctVar);
        if (thB != null && (thB instanceof CancellationException)) {
            throw thB;
        }
        Throwable thB2 = gct.b(fctVar);
        x6r x6rVar = this.c;
        cl20 cl20Var = this.k;
        if (thB2 == null) {
            do {
                value3 = e6xVar.getValue();
            } while (!e6xVar.k(value3, x7r.a((x7r) value3, null, null, false, 3)));
            return cl20Var.b(new t6r(new r6r(this.j, aVar2, privacyPreferenceType2), x6rVar.g, x6rVar.h, x6rVar.i, l4));
        }
        tfj.h(this.f.a(), "PrivacyPreferenceChooserViewModel", "Problem updating privacy level", thB2, null, null, 24);
        do {
            value2 = e6xVar.getValue();
        } while (!e6xVar.k(value2, x7r.a((x7r) value2, null, null, false, 3)));
        x6rVar.getClass();
        return cl20Var.b(v6r.a);
    }

    public final void E6() {
        this.c.getClass();
        this.k.b(s6r.a);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    public final void F6(PrivacyPreferenceChooserConfiguration privacyPreferenceChooserConfiguration) {
        a aVarK0;
        e6x e6xVar;
        Object value;
        privacyPreferenceChooserConfiguration.getClass();
        if (privacyPreferenceChooserConfiguration instanceof PrivacyPreferenceChooserConfiguration.List) {
            PrivacyPreferenceChooserConfiguration.List list = (PrivacyPreferenceChooserConfiguration.List) privacyPreferenceChooserConfiguration;
            if (list.f) {
                a aVar = list.c;
                a.b bVar = a.Companion;
                if (Intrinsics.f(aVar, bVar.getFOLLOWERS_ONLY())) {
                    aVarK0 = bVar.getONLY_ME();
                } else {
                    aVarK0 = privacyPreferenceChooserConfiguration.getC();
                }
            } else {
                aVarK0 = privacyPreferenceChooserConfiguration.getC();
            }
        } else {
            aVarK0 = privacyPreferenceChooserConfiguration.getC();
        }
        this.j = aVarK0;
        do {
            e6xVar = this.h;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, x7r.a((x7r) value, privacyPreferenceChooserConfiguration.getB(), this.j, false, 4)));
    }
}
