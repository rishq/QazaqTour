package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.qazaqtour.qazaqtour.ui.connections.ConnectionsListFragment;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.infra.db.database.content.DatabaseContent;
import com.qazaqtour.infra.db.database.logging.DatabaseLogging;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e00 implements dor {
    public static rs00 A(ss4 ss4Var, to6 to6Var, qt4 qt4Var, qhx qhxVar, wcj wcjVar) {
        to6Var.getClass();
        qt4Var.getClass();
        qhxVar.getClass();
        wcjVar.getClass();
        return new rs00(to6Var, qt4Var, qhxVar, wcjVar);
    }

    public static hy10 B(ss4 ss4Var, z13 z13Var) {
        z13Var.getClass();
        return new hy10(vbh.B(z13Var.getLifecycle()));
    }

    public static xk3 C(e3o e3oVar, Context context, j4d j4dVar, tfj tfjVar) {
        j4dVar.getClass();
        tfjVar.getClass();
        return new xk3(context, j4dVar, tfjVar);
    }

    public static ki a(ofj ofjVar, tfj tfjVar) {
        tfjVar.getClass();
        return new ki(tfjVar);
    }

    public static uy0 b(jy9 jy9Var, to6 to6Var, io6 io6Var) {
        to6Var.getClass();
        io6Var.getClass();
        nn3.Companion.getClass();
        return mn3.a().hasDebugDrawer() ? new vy0(io6Var, to6Var) : new wy0();
    }

    public static qt4 c(ss4 ss4Var, ow4 ow4Var, yza yzaVar, ofy ofyVar) {
        ow4Var.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        return new qt4(ow4Var, yzaVar, ofyVar);
    }

    public static otq d(ss4 ss4Var, uu4 uu4Var, o220 o220Var, qx4 qx4Var, ofy ofyVar) {
        uu4Var.getClass();
        o220Var.getClass();
        qx4Var.getClass();
        ofyVar.getClass();
        return new otq(uu4Var, o220Var, qx4Var, new ir5(), ofyVar);
    }

    public static oe0 e(nv5 nv5Var, g46 g46Var) {
        g46Var.getClass();
        oe0 analyticsLocation = g46Var.a().toAnalyticsLocation();
        cn3.D(analyticsLocation);
        return analyticsLocation;
    }

    public static oe0 f(sx5 sx5Var, qzi qziVar) {
        oe0 oe0Var;
        if (qziVar instanceof kzi) {
            oe0Var = oe0.ThirdPartyProfile;
        } else {
            if (!(qziVar instanceof czi) && !(qziVar instanceof yyi) && !(qziVar instanceof gzi) && !(qziVar instanceof hzi) && !(qziVar instanceof nzi) && !(qziVar instanceof fzi) && !(qziVar instanceof ozi) && !(qziVar instanceof pzi)) {
                k530.a();
                return null;
            }
            oe0Var = oe0.Unknown;
        }
        cn3.D(oe0Var);
        return oe0Var;
    }

    public static c06 g(vo5 vo5Var, wvh wvhVar, i710 i710Var, zz5 zz5Var) {
        vo5Var.getClass();
        wvhVar.getClass();
        i710Var.getClass();
        zz5Var.getClass();
        return new c06(wvhVar, i710Var, zz5Var);
    }

    public static c06 h(vo5 vo5Var, wvh wvhVar, i710 i710Var, zz5 zz5Var) {
        vo5Var.getClass();
        wvhVar.getClass();
        i710Var.getClass();
        zz5Var.getClass();
        return new c06(wvhVar, i710Var, zz5Var);
    }

    public static g46 i(nv5 nv5Var, ConnectionsListFragment connectionsListFragment) {
        Bundle arguments = connectionsListFragment.getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("connection list config") : null;
        g46 g46Var = serializable instanceof g46 ? (g46) serializable : null;
        if (g46Var != null) {
            return g46Var;
        }
        k530.m("configuration not provided");
        return null;
    }

    public static c26 j(nv5 nv5Var, l46 l46Var, anc ancVar, z85 z85Var) {
        l46Var.getClass();
        z85Var.getClass();
        return new c26(l46Var, ancVar, z85Var);
    }

    public static jb6 k(sx5 sx5Var, zyj zyjVar) {
        sx5Var.getClass();
        return new jb6(zyjVar.l);
    }

    public static sg6 l(sx5 sx5Var, qzi qziVar, dor dorVar, dor dorVar2, dor dorVar3, dor dorVar4, dor dorVar5, dor dorVar6, dor dorVar7, dor dorVar8) {
        dorVar.getClass();
        dorVar2.getClass();
        dorVar3.getClass();
        dorVar4.getClass();
        dorVar5.getClass();
        dorVar6.getClass();
        dorVar7.getClass();
        dorVar8.getClass();
        if (qziVar instanceof nzi) {
            Object obj = dorVar.get();
            obj.getClass();
            return (sg6) obj;
        }
        if (qziVar instanceof yyi) {
            Object obj2 = dorVar2.get();
            obj2.getClass();
            return (sg6) obj2;
        }
        if (qziVar instanceof czi) {
            Object obj3 = dorVar3.get();
            obj3.getClass();
            return (sg6) obj3;
        }
        if (qziVar instanceof hzi) {
            Object obj4 = dorVar4.get();
            obj4.getClass();
            return (sg6) obj4;
        }
        if (qziVar instanceof pzi) {
            Object obj5 = dorVar5.get();
            obj5.getClass();
            return (sg6) obj5;
        }
        if (qziVar instanceof kzi) {
            Object obj6 = dorVar6.get();
            obj6.getClass();
            return (sg6) obj6;
        }
        if (qziVar instanceof ozi) {
            Object obj7 = dorVar7.get();
            obj7.getClass();
            return (sg6) obj7;
        }
        if (!(qziVar instanceof fzi)) {
            return new z9a();
        }
        Object obj8 = dorVar8.get();
        obj8.getClass();
        return (sg6) obj8;
    }

    public static Context m(rp1 rp1Var) {
        return rp1Var.b;
    }

    public static i77 n(sx5 sx5Var, hz0 hz0Var, io6 io6Var) {
        hz0Var.getClass();
        io6Var.getClass();
        return new i77(hz0Var, io6Var, (byte) 1);
    }

    public static dc8 o(fv5 fv5Var, DatabaseContent databaseContent) {
        return sh5.b(databaseContent);
    }

    public static id8 p(fv5 fv5Var, DatabaseLogging databaseLogging) {
        databaseLogging.getClass();
        id8 id8VarZ = databaseLogging.z();
        cn3.D(id8VarZ);
        return id8VarZ;
    }

    public static jag q(jy9 jy9Var) {
        return new jag();
    }

    public static m0h r(ss4 ss4Var, b0h b0hVar, yza yzaVar, ofy ofyVar) {
        b0hVar.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        return new m0h(b0hVar, yzaVar, ofyVar);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    public static qzi s(sx5 sx5Var, ContentListFragment contentListFragment, u8h u8hVar) {
        qzi qziVar;
        String string;
        u8hVar.getClass();
        Bundle arguments = contentListFragment.getArguments();
        if (arguments == null || (string = arguments.getString("arg:config")) == null) {
            qziVar = gzi.INSTANCE;
        } else {
            try {
                qziVar = (qzi) u8hVar.b(qzi.Companion.serializer(), string);
            } catch (Exception e) {
                y.b("ListDetailsFragment", "Failed to decode LoadConfig: ".concat(string), e);
                qziVar = null;
            }
            if (qziVar == null) {
                qziVar = gzi.INSTANCE;
            }
        }
        cn3.D(qziVar);
        return qziVar;
    }

    public static zyj t(sx5 sx5Var, ContentListFragment contentListFragment, hm2 hm2Var, sfk sfkVar, cgn cgnVar, v1k v1kVar, j1k j1kVar, xi50 xi50Var) {
        sx5Var.getClass();
        contentListFragment.getClass();
        hm2Var.getClass();
        sfkVar.getClass();
        cgnVar.getClass();
        v1kVar.getClass();
        j1kVar.getClass();
        al5 al5Var = new al5();
        zyj zyjVar = new zyj(hm2Var, sfkVar, cgnVar, v1kVar, j1kVar, al5Var, null, xi50Var);
        contentListFragment.getLifecycle().a(new gd6(zyjVar, al5Var, (byte) 0));
        return zyjVar;
    }

    public static gv10 u(nv5 nv5Var, hz0 hz0Var, yle yleVar) {
        hz0Var.getClass();
        yleVar.getClass();
        return new gv10(hz0Var, yleVar);
    }

    public static gv10 v(sx5 sx5Var, hz0 hz0Var, yle yleVar) {
        hz0Var.getClass();
        yleVar.getClass();
        return new gv10(hz0Var, yleVar);
    }

    public static w46 w(nv5 nv5Var, cdo cdoVar, b0s b0sVar, pil pilVar) {
        cdoVar.getClass();
        b0sVar.getClass();
        pilVar.getClass();
        return new w46(b0sVar, cdoVar, pilVar);
    }

    public static rvs x(s9 s9Var, ki8 ki8Var, ote oteVar) {
        s9Var.getClass();
        oteVar.getClass();
        return new rvs(s9Var, ki8Var, oteVar);
    }

    public static jv7 y(fv5 fv5Var, s9 s9Var, bov bovVar, yza yzaVar, ofy ofyVar, xu7 xu7Var, pyx pyxVar, hue hueVar, fue fueVar, xu6 xu6Var, ko40 ko40Var, doe doeVar, ga6 ga6Var) {
        s9Var.getClass();
        bovVar.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        xu7Var.getClass();
        pyxVar.getClass();
        hueVar.getClass();
        fueVar.getClass();
        doeVar.getClass();
        return new jv7(s9Var, bovVar, yzaVar, xu7Var, pyxVar, ofyVar, hueVar, fueVar, xu6Var, ko40Var, doeVar, ga6Var);
    }

    public static ov7 z(fv5 fv5Var, zk60 zk60Var, yza yzaVar, s0o s0oVar, ofy ofyVar, bov bovVar, gma gmaVar) {
        yzaVar.getClass();
        s0oVar.getClass();
        ofyVar.getClass();
        bovVar.getClass();
        gmaVar.getClass();
        return new ov7(zk60Var, yzaVar, s0oVar, ofyVar, bovVar, gmaVar);
    }
}
