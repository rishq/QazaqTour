package defpackage;

import android.content.Context;
import androidx.core.app.NotificationManagerCompat;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.navigator.NavigatorActivity;
import com.alltrails.infra.db.database.content.DatabaseContent;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.ArrayList;
import java.util.regex.Pattern;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class hki implements dor {
    public static dc8 A(hw5 hw5Var, DatabaseContent databaseContent) {
        return sh5.b(databaseContent);
    }

    public static dzw B(xpu xpuVar) {
        return new dzw(x7v.a);
    }

    public static dc8 C(hw5 hw5Var, DatabaseContent databaseContent) {
        return sh5.b(databaseContent);
    }

    public static l24 a(mr5 mr5Var) {
        return new l24(new v7k(Integer.valueOf(R.dimen.space_16), Integer.valueOf(R.dimen.space_24), Integer.valueOf(R.dimen.space_64), Integer.valueOf(R.dimen.navigator_mapbox_bottom_padding)), null, true, iz4.j(np1.NavigatorLoad, np1.NavigatorLoadTrailDetails, np1.NavigatorLoadMapDetails), Integer.valueOf(R.dimen.mapbox_scalebar_top_padding_navigator), 37);
    }

    public static n7i b(mr5 mr5Var, NavigatorActivity navigatorActivity, hm2 hm2Var, sfk sfkVar, cgn cgnVar, v1k v1kVar, j1k j1kVar, xi50 xi50Var) {
        hm2Var.getClass();
        sfkVar.getClass();
        cgnVar.getClass();
        v1kVar.getClass();
        j1kVar.getClass();
        return new n7i(navigatorActivity, hm2Var, sfkVar, cgnVar, v1kVar, j1kVar, xi50Var);
    }

    public static sca c(yct yctVar) {
        return (sca) rr4.e(yctVar, sca.class);
    }

    public static wca d(yct yctVar) {
        return (wca) rr4.e(yctVar, wca.class);
    }

    public static sda e(yct yctVar) {
        return (sda) rr4.e(yctVar, sda.class);
    }

    public static tfa f(yct yctVar) {
        return (tfa) rr4.e(yctVar, tfa.class);
    }

    public static nga g(yct yctVar) {
        return (nga) rr4.e(yctVar, nga.class);
    }

    public static uma h(yct yctVar) {
        return (uma) rr4.e(yctVar, uma.class);
    }

    public static cna i(yct yctVar) {
        return (cna) rr4.e(yctVar, cna.class);
    }

    public static lna j(yct yctVar) {
        return (lna) rr4.e(yctVar, lna.class);
    }

    public static oea k(ga6 ga6Var, yct yctVar) {
        return (oea) rr4.e(yctVar, oea.class);
    }

    public static ufa l(ga6 ga6Var, yct yctVar) {
        return (ufa) rr4.e(yctVar, ufa.class);
    }

    public static vfa m(ga6 ga6Var, yct yctVar) {
        return (vfa) rr4.e(yctVar, vfa.class);
    }

    public static gyi n(mr5 mr5Var, nre nreVar, dti dtiVar, s0o s0oVar, ofy ofyVar, pui puiVar, hq10 hq10Var, gvi gviVar, zt9 zt9Var, s9 s9Var, yif yifVar, hz0 hz0Var, NotificationManagerCompat notificationManagerCompat, ene eneVar) {
        nreVar.getClass();
        dtiVar.getClass();
        s0oVar.getClass();
        ofyVar.getClass();
        hq10Var.getClass();
        gviVar.getClass();
        s9Var.getClass();
        yifVar.getClass();
        hz0Var.getClass();
        notificationManagerCompat.getClass();
        eneVar.getClass();
        return new gyi(nreVar, dtiVar, s0oVar, ofyVar, puiVar, hq10Var, gviVar, zt9Var, s9Var, yifVar, hz0Var, notificationManagerCompat, eneVar);
    }

    public static jtj o(mr5 mr5Var, x93 x93Var, b27 b27Var, azj azjVar) {
        x93Var.getClass();
        b27Var.getClass();
        azjVar.getClass();
        return new jtj(x93Var, b27Var, azjVar);
    }

    public static x93 p(mr5 mr5Var) {
        return new x93();
    }

    public static htn q(jiu jiuVar, mq50 mq50Var, om9 om9Var, xyb xybVar, ofy ofyVar, n030 n030Var, xvn xvnVar, dsn dsnVar, ti00 ti00Var, aa aaVar, o220 o220Var, s9 s9Var, fvn fvnVar, arn arnVar, dvn dvnVar, oon oonVar, bpe bpeVar, x7s x7sVar, ene eneVar, pn3 pn3Var) {
        jiuVar.getClass();
        ofyVar.getClass();
        dsnVar.getClass();
        ti00Var.getClass();
        o220Var.getClass();
        s9Var.getClass();
        arnVar.getClass();
        dvnVar.getClass();
        oonVar.getClass();
        bpeVar.getClass();
        x7sVar.getClass();
        eneVar.getClass();
        return new htn(jiuVar, mq50Var, om9Var, xybVar, ofyVar, n030Var, xvnVar, dsnVar, ti00Var, aaVar, o220Var, s9Var, fvnVar, arnVar, dvnVar, oonVar, bpeVar, x7sVar, eneVar, pn3Var);
    }

    public static wap r(sx5 sx5Var, ybp ybpVar, oap oapVar, yif yifVar, s0o s0oVar, hz0 hz0Var, tfj tfjVar, kpe kpeVar, ecf ecfVar, g830 g830Var) {
        ybpVar.getClass();
        oapVar.getClass();
        yifVar.getClass();
        s0oVar.getClass();
        hz0Var.getClass();
        tfjVar.getClass();
        kpeVar.getClass();
        g830Var.getClass();
        return new wap(ybpVar, oapVar, yifVar, s0oVar, hz0Var, tfjVar, kpeVar, ecfVar, g830Var);
    }

    public static yct s(c56 c56Var, Context context, OkHttpClient okHttpClient, u8h u8hVar) {
        okHttpClient.getClass();
        u8hVar.getClass();
        m930 m930Var = new m930((byte) 10);
        m930Var.b = okHttpClient;
        ri1.a.getClass();
        m930Var.d(ri1.a(context));
        Pattern pattern = usk.e;
        ((ArrayList) m930Var.d).add(v5g.F(u8hVar, eo1.s(HttpHeaders.Values.APPLICATION_JSON)));
        return m930Var.e();
    }

    public static sez t(mr5 mr5Var, pcz pczVar, r7s r7sVar, Context context, mm00 mm00Var, x93 x93Var, qom qomVar, q0b q0bVar, gif gifVar, s0f s0fVar, wvh wvhVar, tgs tgsVar, to6 to6Var, io6 io6Var, xak xakVar, sfk sfkVar, zt9 zt9Var, b27 b27Var, und undVar, ugm ugmVar, ofm ofmVar, qfm qfmVar) {
        pczVar.getClass();
        r7sVar.getClass();
        context.getClass();
        mm00Var.getClass();
        x93Var.getClass();
        qomVar.getClass();
        wvhVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        xakVar.getClass();
        sfkVar.getClass();
        b27Var.getClass();
        undVar.getClass();
        ugmVar.getClass();
        return new sez(pczVar, r7sVar, context, mm00Var, x93Var, qomVar, q0bVar, gifVar, s0fVar, wvhVar, tgsVar, to6Var, io6Var, xakVar, sfkVar, zt9Var, b27Var, undVar, ugmVar, ofmVar, qfmVar);
    }

    public static k3l u(vo5 vo5Var, s9 s9Var, io6 io6Var, o220 o220Var, k3l k3lVar, sfk sfkVar, ofy ofyVar) {
        vo5Var.getClass();
        s9Var.getClass();
        io6Var.getClass();
        o220Var.getClass();
        sfkVar.getClass();
        ofyVar.getClass();
        return new k3l(s9Var, io6Var, o220Var, k3lVar, ofyVar, sfkVar);
    }

    public static pom v(mr5 mr5Var) {
        return new pom();
    }

    public static dc8 w(hw5 hw5Var, DatabaseContent databaseContent) {
        return sh5.b(databaseContent);
    }

    public static dc8 x(hw5 hw5Var, DatabaseContent databaseContent) {
        return sh5.b(databaseContent);
    }

    public static dc8 y(hw5 hw5Var, DatabaseContent databaseContent) {
        return sh5.b(databaseContent);
    }

    public static dc8 z(hw5 hw5Var, DatabaseContent databaseContent) {
        return sh5.b(databaseContent);
    }
}
