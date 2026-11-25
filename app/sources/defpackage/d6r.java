package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.alltrails.invalid.localmunity.service.privacy.a;
import com.alltrails.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d6r {
    public final uqe a;
    public final whu b;
    public final e6x c;
    public final g1s d;

    public d6r(uqe uqeVar, whu whuVar) {
        this.a = uqeVar;
        this.b = whuVar;
        e6x e6xVarO = al6.O(new i6r(a.d.INSTANCE, (7 & 2) == 0, null));
        this.c = e6xVarO;
        this.d = oo3.s(e6xVarO);
    }

    public final void a() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.c;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, i6r.a((i6r) value, null, false, null, 5)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(h40 h40Var, yk6 yk6Var) {
        b6r b6rVar;
        e6x e6xVar;
        Object value;
        PrivacyPreferenceType.Map map;
        long j;
        if (yk6Var instanceof b6r) {
            b6rVar = (b6r) yk6Var;
            int i = b6rVar.k;
            if ((i & Level.ALL_INT) != 0) {
                b6rVar.k = i - Level.ALL_INT;
            } else {
                b6rVar = new b6r(this, yk6Var);
            }
        } else {
            b6rVar = new b6r(this, yk6Var);
        }
        Object objA = b6rVar.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = b6rVar.k;
        if (i2 == 0) {
            hzg.W(objA);
            b6rVar.h = h40Var;
            b6rVar.k = 1;
            objA = this.a.a(h40Var, b6rVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            h40Var = b6rVar.h;
            hzg.W(objA);
        }
        a aVar = (a) objA;
        do {
            e6xVar = this.c;
            value = e6xVar.getValue();
            w7r w7rVar = com.alltrails.shared.privacy.level.domain.android.a.a;
            map = new PrivacyPreferenceType.Map(h40Var.b);
            j = h40Var.b;
        } while (!e6xVar.k(value, i6r.a((i6r) value, aVar, false, com.alltrails.shared.privacy.level.domain.android.a.a(map, new PrivacyPreferenceChooserConfiguration.Default(new PrivacyPreferenceType.Map(j), aVar, Long.valueOf(j), t7r.Save)), 2)));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(h40 h40Var, Continuation continuation) {
        c6r c6rVar;
        e6x e6xVar;
        Object value;
        if (continuation instanceof c6r) {
            c6rVar = (c6r) continuation;
            int i = c6rVar.j;
            if ((i & Level.ALL_INT) != 0) {
                c6rVar.j = i - Level.ALL_INT;
            } else {
                c6rVar = new c6r(this, (yk6) continuation);
            }
        } else {
            c6rVar = new c6r(this, (yk6) continuation);
        }
        Object objA = c6rVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = c6rVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            c6rVar.j = 1;
            objA = this.a.a(h40Var, c6rVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        a aVar = (a) objA;
        do {
            e6xVar = this.c;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, i6r.a((i6r) value, aVar, true, null, 4)));
        return Unit.a;
    }

    public final Object d(h40 h40Var, a aVar, lwx lwxVar) {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.c;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, i6r.a((i6r) value, aVar, false, null, 4)));
        Object objA = this.b.a(h40Var, aVar, lwxVar);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }
}
