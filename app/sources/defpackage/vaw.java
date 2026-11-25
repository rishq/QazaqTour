package defpackage;

import ch.qos.logback.classic.Level;
import io.ktor.sse.ServerSentEventKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.text.c;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vaw implements oj8 {
    public final boolean a;
    public final tb60 b;
    public final to6 c;
    public final sr1 d;
    public final List e;
    public final Map f;
    public final List g;

    public vaw(boolean z, tb60 tb60Var, to6 to6Var, sr1 sr1Var) {
        to6Var.getClass();
        this.a = z;
        this.b = tb60Var;
        this.c = to6Var;
        this.d = sr1Var;
        zi8 zi8Var = new zi8();
        if (!this.a) {
            zi8Var.c(new cj8("automation"), new cj8("login"));
        }
        Unit unit = Unit.a;
        this.e = CollectionsKt.M0(zi8Var.a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        oi8 oi8Var = oi8.a;
        linkedHashMap.put("email", new ri8(oi8Var, "The email used for logging in", true));
        linkedHashMap.put("password", new ri8(oi8Var, "The password used for logging in", true));
        Unit unit2 = Unit.a;
        this.f = sjk.m(linkedHashMap);
        this.g = a.c("alltrails://automation/login?email=tester@invalid.local&password=test");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.oj8
    public final Object a(ji8 ji8Var, Continuation continuation) {
        uaw uawVar;
        if (continuation instanceof uaw) {
            uawVar = (uaw) continuation;
            int i = uawVar.j;
            if ((i & Level.ALL_INT) != 0) {
                uawVar.j = i - Level.ALL_INT;
            } else {
                uawVar = new uaw(this, (yk6) continuation);
            }
        } else {
            uawVar = new uaw(this, (yk6) continuation);
        }
        uaw uawVar2 = uawVar;
        Object obj = uawVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = uawVar2.j;
        if (i2 == 0) {
            hzg.W(obj);
            if (this.a) {
                rol.Companion.getClass();
                return new rol(y9a.b);
            }
            String strQ = c.q(pjf.T(ji8Var, "email"), ServerSentEventKt.SPACE, Marker.ANY_NON_NULL_MARKER, false);
            String strT = pjf.T(ji8Var, "password");
            String strC = this.d.c();
            uawVar2.j = 1;
            Object objO = ((pl40) this.b.c).o(this.c, strQ, strT, strC, uawVar2);
            if (objO != vo6Var) {
                objO = Unit.a;
            }
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return new rol(w52.X(new oul[]{new srl(null, ezf.Default, kib.INSTANCE, true)}));
    }

    @Override // defpackage.oj8
    public final List b() {
        return this.g;
    }

    @Override // defpackage.oj8
    public final List c() {
        return this.e;
    }

    @Override // defpackage.oj8
    public final String getName() {
        return "SignInDeepLinkStrategy";
    }

    @Override // defpackage.oj8
    public final Map getParameters() {
        return this.f;
    }
}
