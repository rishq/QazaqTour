package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lmz {
    public final hz0 a;
    public final LinkedHashMap b;

    public lmz(hz0 hz0Var) {
        hz0Var.getClass();
        this.a = hz0Var;
        this.b = new LinkedHashMap();
    }

    public static ew0 b(b6z b6zVar) {
        switch (kmz.b[b6zVar.ordinal()]) {
            case 1:
                return ew0.TrailDetailsDescription;
            case 2:
                return ew0.Contact;
            case 3:
                return ew0.Facilities;
            case 4:
                return ew0.GettingThere;
            case 5:
                return ew0.Tips;
            case 6:
                return ew0.Unknown;
            default:
                k530.a();
                return null;
        }
    }

    public static qw0 c(v710 v710Var) {
        if (v710Var instanceof q710) {
            return qw0.AlltrailsSort;
        }
        if (v710Var instanceof t710) {
            return qw0.NewestFirst;
        }
        if (v710Var instanceof u710) {
            return qw0.OldestFirst;
        }
        if (v710Var instanceof r710) {
            return qw0.HighestRated;
        }
        if (v710Var instanceof s710) {
            return qw0.LowestRated;
        }
        k530.a();
        return null;
    }

    public final void a(long j, zg3 zg3Var) {
        mw0 mw0Var;
        zg3Var.getClass();
        int i = kmz.c[zg3Var.ordinal()];
        if (i == 1) {
            mw0Var = mw0.Reviews;
        } else if (i == 2) {
            mw0Var = mw0.Photos;
        } else {
            if (i != 3) {
                k530.a();
                return;
            }
            mw0Var = mw0.Activities;
        }
        this.a.b(new x100(mw0Var, j));
    }
}
