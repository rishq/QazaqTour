package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.model.filter.Filter;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cyr extends kw2 {
    public cyr() {
        super("avg_rating", R.string.rating);
    }

    @Override // defpackage.kw2
    public final Filter a(Filter filter, vzc vzcVar) {
        filter.getClass();
        vzcVar.getClass();
        fyr fyrVar = (fyr) vzcVar;
        Double dValueOf = Double.valueOf(fyrVar.c.getQueryValue());
        if (fyrVar.c == hyr.Any) {
            dValueOf = null;
        }
        j(Filter.copy$default(filter, null, null, false, null, null, null, null, dValueOf, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554303, null));
        return this.c;
    }

    @Override // defpackage.kw2
    public final Filter b(Filter filter) {
        filter.getClass();
        return Filter.copy$default(filter, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554303, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.kw2
    public final Object c(Filter filter, yk6 yk6Var) {
        byr byrVar;
        if (yk6Var instanceof byr) {
            byrVar = (byr) yk6Var;
            int i = byrVar.k;
            if ((i & Level.ALL_INT) != 0) {
                byrVar.k = i - Level.ALL_INT;
            } else {
                byrVar = new byr(this, yk6Var);
            }
        } else {
            byrVar = new byr(this, yk6Var);
        }
        Object obj = byrVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = byrVar.k;
        Object obj2 = null;
        if (i2 == 0) {
            hzg.W(obj);
            byrVar.h = filter;
            byrVar.k = 1;
            super.c(filter, byrVar);
            if (this == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            filter = byrVar.h;
            hzg.W(obj);
        }
        Object objX0 = CollectionsKt.x0(this.d);
        objX0.getClass();
        fyr fyrVar = (fyr) objX0;
        gyr gyrVar = hyr.Companion;
        Double minimumRating = filter.getMinimumRating();
        double dDoubleValue = minimumRating != null ? minimumRating.doubleValue() : 0.0d;
        gyrVar.getClass();
        for (Object obj3 : hyr.getEntries()) {
            if (((hyr) obj3).getQueryValue() == dDoubleValue) {
                obj2 = obj3;
                break;
            }
        }
        hyr hyrVar = (hyr) obj2;
        if (hyrVar == null) {
            hyrVar = hyr.Any;
        }
        hyrVar.getClass();
        fyrVar.c = hyrVar;
        return this;
    }

    @Override // defpackage.kw2
    public final List d() {
        fyr fyrVar = new fyr("RatingFilterField", R.string.rating);
        fyrVar.c = hyr.Any;
        return a.c(fyrVar);
    }

    @Override // defpackage.kw2
    public final boolean f() {
        return false;
    }

    @Override // defpackage.kw2
    public final qzc h() {
        return qzc.RATING_SLIDER;
    }

    @Override // defpackage.kw2
    public final g1d i() {
        return g1d.RATING;
    }
}
