package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class onp {
    public static final /* synthetic */ onp a = new onp();
    public static final List b = iz4.j("permit-required", "entry-fee");
    public static final List c = iz4.j("free-parking", "paid-parking");
    public static final Map d;

    static {
        mx8 mx8Var = zfx.a;
        mx8 mx8Var2 = zfx.a;
        mx8Var2.getClass();
        mx8 mx8Var3 = mx8.a;
        bx8 bx8Var = bx8.p;
        Pair pair = new Pair("small-lot", isg.G(bx8Var));
        mx8Var2.getClass();
        mx8Var2.getClass();
        Pair pair2 = new Pair("medium-lot", isg.H(bx8Var, bx8Var));
        mx8Var2.getClass();
        mx8Var2.getClass();
        mx8Var2.getClass();
        d = sjk.e(pair, pair2, new Pair("large-lot", isg.H(bx8Var, bx8Var, bx8Var)));
    }

    public static snp a(ggz ggzVar) {
        ggzVar.getClass();
        if (ggzVar.getAttributeType() != ggz.b.TrailInfo) {
            lr6.i(ggzVar, "Attempting to load a trail attribute that isn't a parking condition attribute: ");
            return null;
        }
        String uid = ggzVar.getUid();
        if (b.contains(uid)) {
            String uid2 = ggzVar.getUid();
            uid2.getClass();
            String name = ggzVar.getName();
            name.getClass();
            return new nnp(uid2, name);
        }
        if (c.contains(uid)) {
            String uid3 = ggzVar.getUid();
            uid3.getClass();
            String name2 = ggzVar.getName();
            name2.getClass();
            return new pnp(uid3, name2);
        }
        Map map = d;
        if (!map.keySet().contains(uid)) {
            return null;
        }
        String uid4 = ggzVar.getUid();
        uid4.getClass();
        tfg tfgVar = (tfg) sjk.c(ggzVar.getUid(), map);
        String name3 = ggzVar.getName();
        name3.getClass();
        return new qnp(tfgVar, uid4, name3);
    }

    public static int b(qnp qnpVar) {
        qnpVar.getClass();
        String str = qnpVar.b;
        int iHashCode = str.hashCode();
        if (iHashCode == -1771707143) {
            return !str.equals("medium-lot") ? -1 : 1;
        }
        if (iHashCode != -1624387189) {
            return (iHashCode == 757054911 && str.equals("large-lot")) ? 2 : -1;
        }
        return !str.equals("small-lot") ? -1 : 0;
    }

    public static Integer c(qnp qnpVar) {
        qnpVar.getClass();
        String str = qnpVar.b;
        int iHashCode = str.hashCode();
        if (iHashCode == -1771707143) {
            if (str.equals("medium-lot")) {
                return Integer.valueOf(R.string.review_compose_parking_lot_size_description_subtitle_medium);
            }
            return null;
        }
        if (iHashCode == -1624387189) {
            if (str.equals("small-lot")) {
                return Integer.valueOf(R.string.review_compose_parking_lot_size_description_subtitle_small);
            }
            return null;
        }
        if (iHashCode == 757054911 && str.equals("large-lot")) {
            return Integer.valueOf(R.string.review_compose_parking_lot_size_description_subtitle_large);
        }
        return null;
    }
}
