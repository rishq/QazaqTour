package defpackage;

import ch.qos.logback.classic.Level;
import io.ktor.sse.ServerSentEventKt;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.text.c;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mbw implements oj8 {
    public static final Map h = sjk.e(new Pair(0, "Zero"), new Pair(1, "One"), new Pair(2, "Two"), new Pair(3, "Three"), new Pair(4, "Four"), new Pair(5, "Five"), new Pair(6, "Six"), new Pair(7, "Seven"), new Pair(8, "Eight"), new Pair(9, "Nine"), new Pair(10, "Ten"), new Pair(11, "Eleven"), new Pair(12, "Twelve"), new Pair(13, "Thirteen"), new Pair(14, "Fourteen"), new Pair(15, "Fifteen"), new Pair(16, "Sixteen"), new Pair(17, "Seventeen"), new Pair(18, "Eighteen"), new Pair(19, "Nineteen"), new Pair(20, "Twenty"), new Pair(21, "TwentyOne"), new Pair(22, "TwentyTwo"), new Pair(23, "TwentyThree"), new Pair(24, "TwentyFour"), new Pair(25, "TwentyFive"), new Pair(26, "TwentySix"), new Pair(27, "TwentySeven"), new Pair(28, "TwentyEight"), new Pair(29, "TwentyNine"), new Pair(30, "Thirty"), new Pair(31, "ThirtyOne"), new Pair(32, "ThirtyTwo"), new Pair(33, "ThirtyThree"), new Pair(34, "ThirtyFour"), new Pair(35, "ThirtyFive"), new Pair(36, "ThirtySix"), new Pair(37, "ThirtySeven"), new Pair(38, "ThirtyEight"), new Pair(39, "ThirtyNine"), new Pair(40, "Forty"), new Pair(41, "FortyOne"), new Pair(42, "FortyTwo"), new Pair(43, "FortyThree"), new Pair(44, "FortyFour"), new Pair(45, "FortyFive"), new Pair(46, "FortySix"), new Pair(47, "FortySeven"), new Pair(48, "FortyEight"), new Pair(49, "FortyNine"), new Pair(50, "Fifty"), new Pair(51, "FiftyOne"), new Pair(52, "FiftyTwo"), new Pair(53, "FiftyThree"), new Pair(54, "FiftyFour"), new Pair(55, "FiftyFive"), new Pair(56, "FiftySix"), new Pair(57, "FiftySeven"), new Pair(58, "FiftyEight"), new Pair(59, "FiftyNine"));
    public final boolean a;
    public final tb60 b;
    public final to6 c;
    public final sr1 d;
    public final List e;
    public final Map f;
    public final List g;

    public mbw(boolean z, tb60 tb60Var, to6 to6Var, sr1 sr1Var) {
        to6Var.getClass();
        this.a = z;
        this.b = tb60Var;
        this.c = to6Var;
        this.d = sr1Var;
        zi8 zi8Var = new zi8();
        if (!this.a) {
            zi8Var.c(new cj8("automation"), new cj8("signup"));
        }
        Unit unit = Unit.a;
        this.e = CollectionsKt.M0(zi8Var.a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        oi8 oi8Var = oi8.a;
        linkedHashMap.put("email", new ri8(oi8Var, "The email for the new account", true));
        linkedHashMap.put("password", new ri8(oi8Var, "The password for the new account", true));
        linkedHashMap.put("first", new ri8(oi8Var, "The first name for the new account (optional)", true));
        linkedHashMap.put("last", new ri8(oi8Var, "The last name for the new account (optional)", true));
        Unit unit2 = Unit.a;
        this.f = sjk.m(linkedHashMap);
        this.g = a.c("alltrails://automation/signup?email=tester@alltrails.com&password=test&first_name=Test&last_name=User");
    }

    public static String d(int i) {
        return (String) h.getOrDefault(Integer.valueOf(i), "Unknown");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // defpackage.oj8
    public final Object a(ji8 ji8Var, Continuation continuation) {
        lbw lbwVar;
        if (continuation instanceof lbw) {
            lbwVar = (lbw) continuation;
            int i = lbwVar.j;
            if ((i & Level.ALL_INT) != 0) {
                lbwVar.j = i - Level.ALL_INT;
            } else {
                lbwVar = new lbw(this, (yk6) continuation);
            }
        } else {
            lbwVar = new lbw(this, (yk6) continuation);
        }
        Object obj = lbwVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = lbwVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            if (this.a) {
                rol.Companion.getClass();
                return new rol(y9a.b);
            }
            String strC = this.d.c();
            String strQ = c.q(pjf.T(ji8Var, "email"), ServerSentEventKt.SPACE, Marker.ANY_NON_NULL_MARKER, false);
            String strT = pjf.T(ji8Var, "password");
            String strB = ji8Var.b("first");
            if (strB == null) {
                LocalDateTime localDateTimeNow = LocalDateTime.now();
                strB = d6e.m(d(localDateTimeNow.getMonthValue()), d(localDateTimeNow.getDayOfMonth()));
            }
            String str = strB;
            String strB2 = ji8Var.b("last");
            if (strB2 == null) {
                LocalDateTime localDateTimeNow2 = LocalDateTime.now();
                strB2 = d6e.m(d(localDateTimeNow2.getHour()), d(localDateTimeNow2.getMinute()));
            }
            lbwVar.j = 1;
            Object objP = ((ko40) this.b.d).p(this.c, new la(strC, new pg2(null, null), strQ, str, strB2, null, null, null, strT, null), lbwVar);
            if (objP != vo6Var) {
                objP = Unit.a;
            }
            if (objP == vo6Var) {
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
        return "SignupDeepLinkStrategy";
    }

    @Override // defpackage.oj8
    public final Map getParameters() {
        return this.f;
    }
}
