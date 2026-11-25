package defpackage;

import android.content.Context;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.feed.community.CommunityFeedConfiguration;
import com.alltrails.alltrails.ui.BaseFragment;
import com.alltrails.infra.db.database.content.DatabaseContent;
import com.alltrails.infra.db.database.logging.DatabaseLogging;
import com.alltrails.infra.db.database.user.UserDatabase;
import com.alltrails.infra.db.database.usercontent.DatabaseUserContent;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t58 implements dor {
    public static l24 a(vo5 vo5Var) {
        Integer numValueOf = Integer.valueOf(R.dimen.mapbox_scalebar_top_padding_explore);
        Integer numValueOf2 = Integer.valueOf(R.dimen.space_24);
        v7k v7kVar = new v7k(numValueOf2, numValueOf, numValueOf2, Integer.valueOf(R.dimen.map_details_bottom_padding));
        Integer numValueOf3 = Integer.valueOf(R.dimen.space_16);
        return new l24(v7kVar, new v7k(numValueOf3, numValueOf3, Integer.valueOf(R.dimen.space_64), Integer.valueOf(R.dimen.mapbox_attribution_bottom_padding)), true, null, numValueOf, 177);
    }

    public static h65 b(bkc bkcVar, BaseFragment baseFragment, eor eorVar, z85 z85Var, l75 l75Var, io6 io6Var, eyv eyvVar) {
        baseFragment.getClass();
        eorVar.getClass();
        z85Var.getClass();
        io6Var.getClass();
        eyvVar.getClass();
        return new h65(new zjc(baseFragment, (byte) 0), eorVar, new zjc(baseFragment, (byte) 1), l75Var, z85Var, io6Var, eyvVar);
    }

    public static DatabaseContent c(ofy ofyVar, Context context) {
        DatabaseContent databaseContent;
        ofyVar.getClass();
        ga6 ga6Var = DatabaseContent.l;
        DatabaseContent databaseContent2 = DatabaseContent.m;
        if (databaseContent2 != null) {
            return databaseContent2;
        }
        synchronized (ga6Var) {
            databaseContent = DatabaseContent.m;
            if (databaseContent == null) {
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                yut yutVarB = bb20.B(applicationContext, DatabaseContent.class, "database_content.db");
                yutVarB.a(new us(ofyVar));
                databaseContent = (DatabaseContent) yutVarB.b();
                DatabaseContent.m = databaseContent;
            }
        }
        return databaseContent;
    }

    public static DatabaseLogging d(Context context) {
        DatabaseLogging databaseLogging;
        sx5 sx5Var = DatabaseLogging.l;
        DatabaseLogging databaseLogging2 = DatabaseLogging.m;
        if (databaseLogging2 != null) {
            return databaseLogging2;
        }
        synchronized (sx5Var) {
            databaseLogging = DatabaseLogging.m;
            if (databaseLogging == null) {
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                databaseLogging = (DatabaseLogging) bb20.B(applicationContext, DatabaseLogging.class, "database_logging.db").b();
                DatabaseLogging.m = databaseLogging;
            }
        }
        return databaseLogging;
    }

    public static DatabaseUserContent e(Context context) {
        DatabaseUserContent databaseUserContent;
        ir5 ir5Var = DatabaseUserContent.l;
        DatabaseUserContent databaseUserContent2 = DatabaseUserContent.m;
        if (databaseUserContent2 != null) {
            return databaseUserContent2;
        }
        synchronized (ir5Var) {
            databaseUserContent = DatabaseUserContent.m;
            if (databaseUserContent == null) {
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                databaseUserContent = (DatabaseUserContent) bb20.B(applicationContext, DatabaseUserContent.class, "database_user_content.db").b();
                DatabaseUserContent.m = databaseUserContent;
            }
        }
        return databaseUserContent;
    }

    public static zca f(yct yctVar) {
        return (zca) rr4.e(yctVar, zca.class);
    }

    public static sma g(yct yctVar) {
        return (sma) rr4.e(yctVar, sma.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static yjc h(bkc bkcVar, BaseFragment baseFragment) {
        baseFragment.getClass();
        yjc yjcVar = baseFragment instanceof yjc ? (yjc) baseFragment : null;
        return yjcVar == null ? new bex() : yjcVar;
    }

    public static if0 i(bkc bkcVar, CommunityFeedConfiguration communityFeedConfiguration) {
        if0 if0Var;
        communityFeedConfiguration.getClass();
        if (communityFeedConfiguration instanceof CommunityFeedConfiguration.MyFeed) {
            if0Var = if0.MyPosts;
        } else if (communityFeedConfiguration instanceof CommunityFeedConfiguration.Timeline) {
            if0Var = if0.Feed;
        } else if (communityFeedConfiguration instanceof CommunityFeedConfiguration.Local) {
            if0Var = if0.LocationFeed;
        } else if (communityFeedConfiguration instanceof CommunityFeedConfiguration.Single) {
            if0Var = ((CommunityFeedConfiguration.Single) communityFeedConfiguration).c ? if0.MyPosts : if0.ThirdPartyProfilePosts;
        } else {
            if (!(communityFeedConfiguration instanceof CommunityFeedConfiguration.ProfileFeed)) {
                k530.a();
                return null;
            }
            if0Var = ((CommunityFeedConfiguration.ProfileFeed) communityFeedConfiguration).c ? if0.MyPosts : if0.ThirdPartyProfilePosts;
        }
        cn3.D(if0Var);
        return if0Var;
    }

    public static mnc j(us5 us5Var, BaseFragment baseFragment, pic picVar, ygz ygzVar, ijc ijcVar, sb60 sb60Var, jb6 jb6Var, prj prjVar, b95 b95Var, yjc yjcVar, wic wicVar, hz0 hz0Var, ofw ofwVar, joc jocVar, rz0 rz0Var, b0s b0sVar, ae0 ae0Var, if0 if0Var, af0 af0Var, CommunityFeedConfiguration communityFeedConfiguration, b55 b55Var, tnc tncVar, yle yleVar, mlw mlwVar) {
        baseFragment.getClass();
        ygzVar.getClass();
        jb6Var.getClass();
        prjVar.getClass();
        b95Var.getClass();
        yjcVar.getClass();
        wicVar.getClass();
        hz0Var.getClass();
        ofwVar.getClass();
        rz0Var.getClass();
        b0sVar.getClass();
        ae0Var.getClass();
        if0Var.getClass();
        af0Var.getClass();
        communityFeedConfiguration.getClass();
        b55Var.getClass();
        tncVar.getClass();
        yleVar.getClass();
        mlwVar.getClass();
        return new mnc(tncVar, baseFragment, picVar, jb6Var, mlwVar, b95Var, yjcVar, ijcVar, sb60Var, wicVar, hz0Var, ofwVar, jocVar, rz0Var, b0sVar, if0Var, af0Var, communityFeedConfiguration, b55Var, prjVar, ae0Var, ygzVar, yleVar);
    }

    public static tnc k(bkc bkcVar, BaseFragment baseFragment, hys hysVar, pnc pncVar) {
        baseFragment.getClass();
        pncVar.getClass();
        return new tnc(vbh.B(baseFragment.getLifecycle()), hysVar, pncVar);
    }

    public static ae0 l(xic xicVar, CommunityFeedConfiguration communityFeedConfiguration) {
        ae0 ae0Var;
        communityFeedConfiguration.getClass();
        if (communityFeedConfiguration instanceof CommunityFeedConfiguration.Timeline) {
            ae0Var = ae0.CommunityTabFeedView;
        } else if (communityFeedConfiguration instanceof CommunityFeedConfiguration.MyFeed) {
            ae0Var = ae0.CommunityTabMyPostsView;
        } else if (communityFeedConfiguration instanceof CommunityFeedConfiguration.Local) {
            ae0Var = ae0.CommunityTabLocationFeedView;
        } else if (communityFeedConfiguration instanceof CommunityFeedConfiguration.Single) {
            ae0Var = ae0.Unknown;
        } else {
            if (!(communityFeedConfiguration instanceof CommunityFeedConfiguration.ProfileFeed)) {
                k530.a();
                return null;
            }
            ae0Var = ((CommunityFeedConfiguration.ProfileFeed) communityFeedConfiguration).c ? ae0.CommunityTabMyPostsView : ae0.ThirdPartyProfilePosts;
        }
        cn3.D(ae0Var);
        return ae0Var;
    }

    public static zyj m(bkc bkcVar, m7i m7iVar, hm2 hm2Var, sfk sfkVar, cgn cgnVar, v1k v1kVar, j1k j1kVar, xi50 xi50Var) {
        m7iVar.getClass();
        hm2Var.getClass();
        sfkVar.getClass();
        cgnVar.getClass();
        v1kVar.getClass();
        j1kVar.getClass();
        al5 al5Var = new al5();
        zyj zyjVar = new zyj(hm2Var, sfkVar, cgnVar, v1kVar, j1kVar, al5Var, null, xi50Var);
        m7iVar.a(new gd6(zyjVar, al5Var, (byte) 2));
        return zyjVar;
    }

    public static jhk n(vo5 vo5Var, m930 m930Var, faj fajVar, io6 io6Var) {
        vo5Var.getClass();
        fajVar.getClass();
        io6Var.getClass();
        return new jhk(m930Var, fajVar, io6Var);
    }

    public static xgt o(fv5 fv5Var, UserDatabase userDatabase) {
        userDatabase.getClass();
        dht dhtVarE = userDatabase.E();
        cn3.D(dhtVarE);
        return dhtVarE;
    }

    public static ygt p(fv5 fv5Var, UserDatabase userDatabase) {
        userDatabase.getClass();
        dht dhtVarE = userDatabase.E();
        cn3.D(dhtVarE);
        return dhtVarE;
    }

    public static yov q(cv5 cv5Var, yct yctVar) {
        return (yov) rr4.e(yctVar, yov.class);
    }

    public static zov r(cv5 cv5Var, yct yctVar) {
        return (zov) rr4.e(yctVar, zov.class);
    }

    public static wla s(yct yctVar) {
        return (wla) rr4.e(yctVar, wla.class);
    }

    public static x700 t(fv5 fv5Var, UserDatabase userDatabase) {
        userDatabase.getClass();
        x700 x700VarN = userDatabase.N();
        cn3.D(x700VarN);
        return x700VarN;
    }
}
