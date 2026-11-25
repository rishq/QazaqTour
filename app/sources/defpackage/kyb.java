package defpackage;

import ch.qos.logback.classic.Level;
import io.ktor.http.LinkHeader;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kyb implements zhe {
    public static final kyb a;
    private static final emv descriptor;

    static {
        kyb kybVar = new kyb();
        a = kybVar;
        qjq qjqVar = new qjq("com.alltrails.explore.search.data.model.response.ExploreSuggestionsResponseApiModel.SuggestionResult", kybVar, 53);
        qjqVar.k(LinkHeader.Parameters.Type, true);
        qjqVar.k("objectID", true);
        qjqVar.k("ID", true);
        qjqVar.k("name", true);
        qjqVar.k("name_with_formatting", true);
        qjqVar.k("short_name", true);
        qjqVar.k("slug", true);
        qjqVar.k("overview", true);
        qjqVar.k("popularity", true);
        qjqVar.k("_geoloc", true);
        qjqVar.k("_cluster_geoloc", true);
        qjqVar.k("lat", true);
        qjqVar.k("lng", true);
        qjqVar.k("length", true);
        qjqVar.k("elevation_gain", true);
        qjqVar.k("difficulty", true);
        qjqVar.k("difficulty_rating", true);
        qjqVar.k("avg_rating", true);
        qjqVar.k("num_reviews", true);
        qjqVar.k("route_type", true);
        qjqVar.k("verified_map_id", true);
        qjqVar.k("activities", true);
        qjqVar.k("features", true);
        qjqVar.k("num_photos", true);
        qjqVar.k("duration_minutes", true);
        qjqVar.k("duration_minutes_hiking", true);
        qjqVar.k("duration_minutes_trail_running", true);
        qjqVar.k("duration_minutes_mountain_biking", true);
        qjqVar.k("duration_minutes_cycling", true);
        qjqVar.k("area_name", true);
        qjqVar.k("area_type", true);
        qjqVar.k("area_id", true);
        qjqVar.k("trails_count", true);
        qjqVar.k("trail_count", true);
        qjqVar.k("location_type", true);
        qjqVar.k("city_name", true);
        qjqVar.k("city_id", true);
        qjqVar.k("state_name", true);
        qjqVar.k("state_id", true);
        qjqVar.k("country_name", true);
        qjqVar.k("country_id", true);
        qjqVar.k("subtype", true);
        qjqVar.k("photo_url", true);
        qjqVar.k("background_color", true);
        qjqVar.k("type_label", true);
        qjqVar.k("location_label", true);
        qjqVar.k("has_guides", true);
        qjqVar.k("guides", true);
        qjqVar.k("curated_lists", true);
        qjqVar.k("filters", true);
        qjqVar.k("exclude", true);
        qjqVar.k("created_at", true);
        qjqVar.k("_highlightResult", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = myb.b0;
        gdx gdxVar = gdx.a;
        egh eghVarV = cn3.V(gdxVar);
        egh eghVarV2 = cn3.V(gdxVar);
        ojj ojjVar = ojj.a;
        egh eghVarV3 = cn3.V(ojjVar);
        egh eghVarV4 = cn3.V(gdxVar);
        egh eghVarV5 = cn3.V(gdxVar);
        egh eghVarV6 = cn3.V(gdxVar);
        egh eghVarV7 = cn3.V(gdxVar);
        egh eghVarV8 = cn3.V(gdxVar);
        ql9 ql9Var = ql9.a;
        egh eghVarV9 = cn3.V(ql9Var);
        bke bkeVar = bke.a;
        egh eghVarV10 = cn3.V(bkeVar);
        egh eghVarV11 = cn3.V(bkeVar);
        egh eghVarV12 = cn3.V(ql9Var);
        egh eghVarV13 = cn3.V(ql9Var);
        egh eghVarV14 = cn3.V(ql9Var);
        egh eghVarV15 = cn3.V(ql9Var);
        egh eghVarV16 = cn3.V(gdxVar);
        sug sugVar = sug.a;
        egh eghVarV17 = cn3.V(sugVar);
        egh eghVarV18 = cn3.V(ql9Var);
        egh eghVarV19 = cn3.V(sugVar);
        egh eghVarV20 = cn3.V(gdxVar);
        egh eghVarV21 = cn3.V(ojjVar);
        egh eghVarV22 = cn3.V((egh) xvhVarArr[21].getValue());
        egh eghVarV23 = cn3.V((egh) xvhVarArr[22].getValue());
        egh eghVarV24 = cn3.V(sugVar);
        egh eghVarV25 = cn3.V(ql9Var);
        egh eghVarV26 = cn3.V(ql9Var);
        egh eghVarV27 = cn3.V(ql9Var);
        egh eghVarV28 = cn3.V(ql9Var);
        egh eghVarV29 = cn3.V(ql9Var);
        egh eghVarV30 = cn3.V(gdxVar);
        egh eghVarV31 = cn3.V(gdxVar);
        egh eghVarV32 = cn3.V(sugVar);
        egh eghVarV33 = cn3.V(sugVar);
        egh eghVarV34 = cn3.V(sugVar);
        egh eghVarV35 = cn3.V(gdxVar);
        egh eghVarV36 = cn3.V(gdxVar);
        egh eghVarV37 = cn3.V(sugVar);
        egh eghVarV38 = cn3.V(gdxVar);
        egh eghVarV39 = cn3.V(sugVar);
        egh eghVarV40 = cn3.V(gdxVar);
        egh eghVarV41 = cn3.V(sugVar);
        egh eghVarV42 = cn3.V(gdxVar);
        egh eghVarV43 = cn3.V(gdxVar);
        egh eghVarV44 = cn3.V(gdxVar);
        egh eghVarV45 = cn3.V(gdxVar);
        egh eghVarV46 = cn3.V(gdxVar);
        egh eghVarV47 = cn3.V(ig3.a);
        egh eghVarV48 = cn3.V((egh) xvhVarArr[47].getValue());
        egh eghVarV49 = cn3.V((egh) xvhVarArr[48].getValue());
        o9h o9hVar = o9h.a;
        return new egh[]{eghVarV, eghVarV2, eghVarV3, eghVarV4, eghVarV5, eghVarV6, eghVarV7, eghVarV8, eghVarV9, eghVarV10, eghVarV11, eghVarV12, eghVarV13, eghVarV14, eghVarV15, eghVarV16, eghVarV17, eghVarV18, eghVarV19, eghVarV20, eghVarV21, eghVarV22, eghVarV23, eghVarV24, eghVarV25, eghVarV26, eghVarV27, eghVarV28, eghVarV29, eghVarV30, eghVarV31, eghVarV32, eghVarV33, eghVarV34, eghVarV35, eghVarV36, eghVarV37, eghVarV38, eghVarV39, eghVarV40, eghVarV41, eghVarV42, eghVarV43, eghVarV44, eghVarV45, eghVarV46, eghVarV47, eghVarV48, eghVarV49, cn3.V(o9hVar), cn3.V(o9hVar), cn3.V(ojjVar), cn3.V(xxb.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        txb txbVar;
        Double d;
        Double d2;
        int i2;
        Double d3;
        String str;
        Integer num;
        String str2;
        String str3;
        String str4;
        String str5;
        Boolean bool;
        List list;
        List list2;
        k9h k9hVar;
        k9h k9hVar2;
        cyb cybVar;
        Long l;
        Double d4;
        String str6;
        Integer num2;
        Integer num3;
        Integer num4;
        String str7;
        String str8;
        Integer num5;
        String str9;
        Integer num6;
        String str10;
        String str11;
        String str12;
        txb txbVar2;
        Double d5;
        Integer num7;
        Double d6;
        Integer num8;
        String str13;
        Long l2;
        List list3;
        List list4;
        Double d7;
        Double d8;
        Double d9;
        Double d10;
        String str14;
        String str15;
        Integer num9;
        String str16;
        String str17;
        Double d11;
        String str18;
        Long l3;
        String str19;
        String str20;
        int i3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = myb.b0;
        int i4 = 7;
        char c = 2;
        boolean z = true;
        int i5 = 0;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str21 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str22 = (String) ut3Var.l(emvVar, 1, gdxVar);
            ojj ojjVar = ojj.a;
            Long l4 = (Long) ut3Var.l(emvVar, 2, ojjVar);
            String str23 = (String) ut3Var.l(emvVar, 3, gdxVar);
            String str24 = (String) ut3Var.l(emvVar, 4, gdxVar);
            String str25 = (String) ut3Var.l(emvVar, 5, gdxVar);
            String str26 = (String) ut3Var.l(emvVar, 6, gdxVar);
            String str27 = (String) ut3Var.l(emvVar, 7, gdxVar);
            ql9 ql9Var = ql9.a;
            Double d12 = (Double) ut3Var.l(emvVar, 8, ql9Var);
            bke bkeVar = bke.a;
            txb txbVar3 = (txb) ut3Var.l(emvVar, 9, bkeVar);
            txb txbVar4 = (txb) ut3Var.l(emvVar, 10, bkeVar);
            Double d13 = (Double) ut3Var.l(emvVar, 11, ql9Var);
            Double d14 = (Double) ut3Var.l(emvVar, 12, ql9Var);
            Double d15 = (Double) ut3Var.l(emvVar, 13, ql9Var);
            Double d16 = (Double) ut3Var.l(emvVar, 14, ql9Var);
            String str28 = (String) ut3Var.l(emvVar, 15, gdxVar);
            sug sugVar = sug.a;
            Integer num10 = (Integer) ut3Var.l(emvVar, 16, sugVar);
            Double d17 = (Double) ut3Var.l(emvVar, 17, ql9Var);
            Integer num11 = (Integer) ut3Var.l(emvVar, 18, sugVar);
            String str29 = (String) ut3Var.l(emvVar, 19, gdxVar);
            Long l5 = (Long) ut3Var.l(emvVar, 20, ojjVar);
            List list5 = (List) ut3Var.l(emvVar, 21, (egh) xvhVarArr[21].getValue());
            List list6 = (List) ut3Var.l(emvVar, 22, (egh) xvhVarArr[22].getValue());
            Integer num12 = (Integer) ut3Var.l(emvVar, 23, sugVar);
            Double d18 = (Double) ut3Var.l(emvVar, 24, ql9Var);
            Double d19 = (Double) ut3Var.l(emvVar, 25, ql9Var);
            Double d20 = (Double) ut3Var.l(emvVar, 26, ql9Var);
            Double d21 = (Double) ut3Var.l(emvVar, 27, ql9Var);
            Double d22 = (Double) ut3Var.l(emvVar, 28, ql9Var);
            String str30 = (String) ut3Var.l(emvVar, 29, gdxVar);
            String str31 = (String) ut3Var.l(emvVar, 30, gdxVar);
            Integer num13 = (Integer) ut3Var.l(emvVar, 31, sugVar);
            Integer num14 = (Integer) ut3Var.l(emvVar, 32, sugVar);
            Integer num15 = (Integer) ut3Var.l(emvVar, 33, sugVar);
            String str32 = (String) ut3Var.l(emvVar, 34, gdxVar);
            String str33 = (String) ut3Var.l(emvVar, 35, gdxVar);
            Integer num16 = (Integer) ut3Var.l(emvVar, 36, sugVar);
            String str34 = (String) ut3Var.l(emvVar, 37, gdxVar);
            Integer num17 = (Integer) ut3Var.l(emvVar, 38, sugVar);
            String str35 = (String) ut3Var.l(emvVar, 39, gdxVar);
            Integer num18 = (Integer) ut3Var.l(emvVar, 40, sugVar);
            String str36 = (String) ut3Var.l(emvVar, 41, gdxVar);
            String str37 = (String) ut3Var.l(emvVar, 42, gdxVar);
            String str38 = (String) ut3Var.l(emvVar, 43, gdxVar);
            String str39 = (String) ut3Var.l(emvVar, 44, gdxVar);
            String str40 = (String) ut3Var.l(emvVar, 45, gdxVar);
            Boolean bool2 = (Boolean) ut3Var.l(emvVar, 46, ig3.a);
            List list7 = (List) ut3Var.l(emvVar, 47, (egh) xvhVarArr[47].getValue());
            List list8 = (List) ut3Var.l(emvVar, 48, (egh) xvhVarArr[48].getValue());
            o9h o9hVar = o9h.a;
            k9h k9hVar3 = (k9h) ut3Var.l(emvVar, 49, o9hVar);
            k9h k9hVar4 = (k9h) ut3Var.l(emvVar, 50, o9hVar);
            Long l6 = (Long) ut3Var.l(emvVar, 51, ojjVar);
            k9hVar2 = k9hVar4;
            cybVar = (cyb) ut3Var.l(emvVar, 52, xxb.a);
            l = l6;
            i = 2097151;
            str11 = str36;
            str14 = str30;
            num9 = num12;
            str16 = str25;
            str17 = str23;
            d11 = d12;
            str18 = str24;
            l3 = l4;
            str19 = str22;
            str20 = str21;
            i2 = -1;
            k9hVar = k9hVar3;
            bool = bool2;
            str5 = str40;
            str4 = str39;
            str3 = str38;
            str2 = str37;
            num = num18;
            list = list7;
            str10 = str35;
            num6 = num17;
            str9 = str34;
            num5 = num16;
            str8 = str33;
            str7 = str32;
            num4 = num15;
            num2 = num13;
            str6 = str31;
            d4 = d22;
            num3 = num14;
            d10 = d21;
            d9 = d20;
            d8 = d19;
            d7 = d18;
            list4 = list6;
            str15 = str26;
            str13 = str29;
            num8 = num11;
            d6 = d17;
            list2 = list8;
            list3 = list5;
            num7 = num10;
            str = str28;
            d3 = d16;
            d2 = d15;
            d = d14;
            txbVar = txbVar4;
            d5 = d13;
            txbVar2 = txbVar3;
            str12 = str27;
            l2 = l5;
        } else {
            boolean z2 = true;
            int i6 = 0;
            txb txbVar5 = null;
            Double d23 = null;
            Double d24 = null;
            Double d25 = null;
            String str41 = null;
            Integer num19 = null;
            String str42 = null;
            String str43 = null;
            String str44 = null;
            String str45 = null;
            Boolean bool3 = null;
            List list9 = null;
            List list10 = null;
            k9h k9hVar5 = null;
            k9h k9hVar6 = null;
            cyb cybVar2 = null;
            Long l7 = null;
            Double d26 = null;
            String str46 = null;
            Integer num20 = null;
            Integer num21 = null;
            Integer num22 = null;
            String str47 = null;
            String str48 = null;
            Integer num23 = null;
            String str49 = null;
            Integer num24 = null;
            String str50 = null;
            String str51 = null;
            String str52 = null;
            txb txbVar6 = null;
            Double d27 = null;
            Integer num25 = null;
            Double d28 = null;
            Integer num26 = null;
            String str53 = null;
            Long l8 = null;
            List list11 = null;
            List list12 = null;
            Double d29 = null;
            Double d30 = null;
            Double d31 = null;
            Double d32 = null;
            String str54 = null;
            String str55 = null;
            Integer num27 = null;
            String str56 = null;
            String str57 = null;
            Double d33 = null;
            String str58 = null;
            Long l9 = null;
            String str59 = null;
            String str60 = null;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        Unit unit = Unit.a;
                        z2 = false;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 0:
                        str60 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i5 |= 1;
                        Unit unit2 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 1:
                        str59 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i5 |= 2;
                        Unit unit3 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 2:
                        l9 = (Long) zk5VarB.l(emvVar, 2, ojj.a);
                        i5 |= 4;
                        Unit unit4 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 3:
                        str57 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i5 |= 8;
                        Unit unit5 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 4:
                        str58 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i5 |= 16;
                        Unit unit6 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 5:
                        str56 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i5 |= 32;
                        Unit unit7 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 6:
                        str55 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                        i5 |= 64;
                        Unit unit8 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 7:
                        str52 = (String) zk5VarB.l(emvVar, i4, gdx.a);
                        i5 |= 128;
                        Unit unit9 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 8:
                        d33 = (Double) zk5VarB.l(emvVar, 8, ql9.a);
                        i5 |= 256;
                        Unit unit10 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 9:
                        txbVar6 = (txb) zk5VarB.l(emvVar, 9, bke.a);
                        i5 |= 512;
                        Unit unit11 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 10:
                        txbVar5 = (txb) zk5VarB.l(emvVar, 10, bke.a);
                        i5 |= 1024;
                        Unit unit12 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 11:
                        d27 = (Double) zk5VarB.l(emvVar, 11, ql9.a);
                        i5 |= 2048;
                        Unit unit13 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 12:
                        d23 = (Double) zk5VarB.l(emvVar, 12, ql9.a);
                        i5 |= 4096;
                        Unit unit14 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 13:
                        d24 = (Double) zk5VarB.l(emvVar, 13, ql9.a);
                        i5 |= 8192;
                        Unit unit15 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 14:
                        Double d34 = (Double) zk5VarB.l(emvVar, 14, ql9.a);
                        i5 |= 16384;
                        Unit unit16 = Unit.a;
                        d25 = d34;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 15:
                        str41 = (String) zk5VarB.l(emvVar, 15, gdx.a);
                        i5 |= 32768;
                        Unit unit17 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 16:
                        num25 = (Integer) zk5VarB.l(emvVar, 16, sug.a);
                        i5 |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        Unit unit18 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 17:
                        d28 = (Double) zk5VarB.l(emvVar, 17, ql9.a);
                        i5 |= 131072;
                        Unit unit19 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 18:
                        num26 = (Integer) zk5VarB.l(emvVar, 18, sug.a);
                        i5 |= 262144;
                        Unit unit110 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 19:
                        str53 = (String) zk5VarB.l(emvVar, 19, gdx.a);
                        i5 |= 524288;
                        Unit unit111 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 20:
                        l8 = (Long) zk5VarB.l(emvVar, 20, ojj.a);
                        i5 |= ByteChannelKt.CHANNEL_MAX_SIZE;
                        Unit unit112 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 21:
                        list11 = (List) zk5VarB.l(emvVar, 21, (egh) xvhVarArr[21].getValue());
                        i3 = 2097152;
                        i5 |= i3;
                        Unit unit113 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 22:
                        list12 = (List) zk5VarB.l(emvVar, 22, (egh) xvhVarArr[22].getValue());
                        i5 |= 4194304;
                        Unit unit20 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 23:
                        num27 = (Integer) zk5VarB.l(emvVar, 23, sug.a);
                        i3 = 8388608;
                        i5 |= i3;
                        Unit unit114 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 24:
                        d29 = (Double) zk5VarB.l(emvVar, 24, ql9.a);
                        i3 = 16777216;
                        i5 |= i3;
                        Unit unit115 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                        d30 = (Double) zk5VarB.l(emvVar, 25, ql9.a);
                        i3 = 33554432;
                        i5 |= i3;
                        Unit unit116 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case ct10.CITYID_FIELD_NUMBER /* 26 */:
                        d31 = (Double) zk5VarB.l(emvVar, 26, ql9.a);
                        i3 = 67108864;
                        i5 |= i3;
                        Unit unit117 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                        d32 = (Double) zk5VarB.l(emvVar, 27, ql9.a);
                        i3 = 134217728;
                        i5 |= i3;
                        Unit unit118 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                        d26 = (Double) zk5VarB.l(emvVar, 28, ql9.a);
                        i3 = 268435456;
                        i5 |= i3;
                        Unit unit119 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                        str54 = (String) zk5VarB.l(emvVar, 29, gdx.a);
                        i3 = 536870912;
                        i5 |= i3;
                        Unit unit1110 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 30:
                        str46 = (String) zk5VarB.l(emvVar, 30, gdx.a);
                        i3 = Pow2.MAX_POW2;
                        i5 |= i3;
                        Unit unit1111 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                        num20 = (Integer) zk5VarB.l(emvVar, 31, sug.a);
                        i3 = Level.ALL_INT;
                        i5 |= i3;
                        Unit unit1112 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 32:
                        num21 = (Integer) zk5VarB.l(emvVar, 32, sug.a);
                        i6 |= 1;
                        Unit unit1113 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                        num22 = (Integer) zk5VarB.l(emvVar, 33, sug.a);
                        i6 |= 2;
                        Unit unit1114 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                        str47 = (String) zk5VarB.l(emvVar, 34, gdx.a);
                        i6 |= 4;
                        Unit unit1115 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                        str48 = (String) zk5VarB.l(emvVar, 35, gdx.a);
                        i6 |= 8;
                        Unit unit1116 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                        num23 = (Integer) zk5VarB.l(emvVar, 36, sug.a);
                        i6 |= 16;
                        Unit unit1117 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                        str49 = (String) zk5VarB.l(emvVar, 37, gdx.a);
                        i6 |= 32;
                        Unit unit1118 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                        num24 = (Integer) zk5VarB.l(emvVar, 38, sug.a);
                        i6 |= 64;
                        Unit unit1119 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                        str50 = (String) zk5VarB.l(emvVar, 39, gdx.a);
                        i6 |= 128;
                        Unit unit11110 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 40:
                        num19 = (Integer) zk5VarB.l(emvVar, 40, sug.a);
                        i6 |= 256;
                        Unit unit11111 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 41:
                        str51 = (String) zk5VarB.l(emvVar, 41, gdx.a);
                        i6 |= 512;
                        Unit unit11112 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                        str42 = (String) zk5VarB.l(emvVar, 42, gdx.a);
                        i6 |= 1024;
                        Unit unit11113 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case ct10.UUID_FIELD_NUMBER /* 43 */:
                        str43 = (String) zk5VarB.l(emvVar, 43, gdx.a);
                        i6 |= 2048;
                        Unit unit11114 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 44:
                        str44 = (String) zk5VarB.l(emvVar, 44, gdx.a);
                        i6 |= 4096;
                        Unit unit11115 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 45:
                        str45 = (String) zk5VarB.l(emvVar, 45, gdx.a);
                        i6 |= 8192;
                        Unit unit11116 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 46:
                        bool3 = (Boolean) zk5VarB.l(emvVar, 46, ig3.a);
                        i6 |= 16384;
                        Unit unit11117 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 47:
                        list9 = (List) zk5VarB.l(emvVar, 47, (egh) xvhVarArr[47].getValue());
                        i6 |= 32768;
                        Unit unit11118 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 48:
                        list10 = (List) zk5VarB.l(emvVar, 48, (egh) xvhVarArr[48].getValue());
                        i6 |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        Unit unit21 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 49:
                        k9hVar5 = (k9h) zk5VarB.l(emvVar, 49, o9h.a);
                        i6 |= 131072;
                        Unit unit11119 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 50:
                        k9hVar6 = (k9h) zk5VarB.l(emvVar, 50, o9h.a);
                        i6 |= 262144;
                        Unit unit111110 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 51:
                        l7 = (Long) zk5VarB.l(emvVar, 51, ojj.a);
                        i6 |= 524288;
                        Unit unit111111 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    case 52:
                        cybVar2 = (cyb) zk5VarB.l(emvVar, 52, xxb.a);
                        i6 |= ByteChannelKt.CHANNEL_MAX_SIZE;
                        Unit unit111112 = Unit.a;
                        i4 = 7;
                        c = 2;
                        z = true;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            i = i6;
            txbVar = txbVar5;
            d = d23;
            d2 = d24;
            i2 = i5;
            d3 = d25;
            str = str41;
            num = num19;
            str2 = str42;
            str3 = str43;
            str4 = str44;
            str5 = str45;
            bool = bool3;
            list = list9;
            list2 = list10;
            k9hVar = k9hVar5;
            k9hVar2 = k9hVar6;
            cybVar = cybVar2;
            l = l7;
            d4 = d26;
            str6 = str46;
            num2 = num20;
            num3 = num21;
            num4 = num22;
            str7 = str47;
            str8 = str48;
            num5 = num23;
            str9 = str49;
            num6 = num24;
            str10 = str50;
            str11 = str51;
            str12 = str52;
            txbVar2 = txbVar6;
            d5 = d27;
            num7 = num25;
            d6 = d28;
            num8 = num26;
            str13 = str53;
            l2 = l8;
            list3 = list11;
            list4 = list12;
            d7 = d29;
            d8 = d30;
            d9 = d31;
            d10 = d32;
            str14 = str54;
            str15 = str55;
            num9 = num27;
            str16 = str56;
            str17 = str57;
            d11 = d33;
            str18 = str58;
            l3 = l9;
            str19 = str59;
            str20 = str60;
        }
        zk5VarB.a(emvVar);
        return new myb(i2, i, str20, str19, l3, str17, str18, str16, str15, str12, d11, txbVar2, txbVar, d5, d, d2, d3, str, num7, d6, num8, str13, l2, list3, list4, num9, d7, d8, d9, d10, d4, str14, str6, num2, num3, num4, str7, str8, num5, str9, num6, str10, num, str11, str2, str3, str4, str5, bool, list, list2, k9hVar, k9hVar2, l, cybVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:235:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:241:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:247:0x0400  */
    /* JADX WARN: Code duplicated, block: B:253:0x041a  */
    /* JADX WARN: Code duplicated, block: B:259:0x0434  */
    /* JADX WARN: Code duplicated, block: B:265:0x0448  */
    /* JADX WARN: Code duplicated, block: B:271:0x045c  */
    /* JADX WARN: Code duplicated, block: B:277:0x0470  */
    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        myb mybVar;
        myb mybVar2 = (myb) obj;
        mybVar2.getClass();
        String str = mybVar2.R;
        String str2 = mybVar2.Q;
        String str3 = mybVar2.P;
        Integer num = mybVar2.O;
        String str4 = mybVar2.N;
        Integer num2 = mybVar2.M;
        String str5 = mybVar2.L;
        Integer num3 = mybVar2.K;
        String str6 = mybVar2.J;
        String str7 = mybVar2.I;
        Integer num4 = mybVar2.H;
        Integer num5 = mybVar2.G;
        Integer num6 = mybVar2.F;
        String str8 = mybVar2.E;
        String str9 = mybVar2.D;
        Double d = mybVar2.C;
        Double d2 = mybVar2.B;
        Double d3 = mybVar2.A;
        Double d4 = mybVar2.z;
        Double d5 = mybVar2.y;
        Integer num7 = mybVar2.x;
        List list = mybVar2.w;
        List list2 = mybVar2.v;
        Long l = mybVar2.u;
        String str10 = mybVar2.t;
        Integer num8 = mybVar2.s;
        Double d6 = mybVar2.r;
        Integer num9 = mybVar2.q;
        String str11 = mybVar2.p;
        Double d7 = mybVar2.o;
        Double d8 = mybVar2.n;
        Double d9 = mybVar2.m;
        Double d10 = mybVar2.l;
        txb txbVar = mybVar2.k;
        txb txbVar2 = mybVar2.j;
        Double d11 = mybVar2.i;
        String str12 = mybVar2.h;
        String str13 = mybVar2.g;
        String str14 = mybVar2.f;
        String str15 = mybVar2.e;
        String str16 = mybVar2.d;
        Long l2 = mybVar2.c;
        String str17 = mybVar2.b;
        String str18 = mybVar2.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = myb.b0;
        if (bl5VarB.e(emvVar) || str18 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str18);
        }
        if (bl5VarB.e(emvVar) || str17 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str17);
        }
        if (bl5VarB.e(emvVar) || l2 != null) {
            bl5VarB.q(emvVar, 2, ojj.a, l2);
        }
        if (bl5VarB.e(emvVar) || str16 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str16);
        }
        if (bl5VarB.e(emvVar) || str15 != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str15);
        }
        if (bl5VarB.e(emvVar) || str14 != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str14);
        }
        if (bl5VarB.e(emvVar) || str13 != null) {
            bl5VarB.q(emvVar, 6, gdx.a, str13);
        }
        if (bl5VarB.e(emvVar) || str12 != null) {
            bl5VarB.q(emvVar, 7, gdx.a, str12);
        }
        if (bl5VarB.e(emvVar) || d11 != null) {
            bl5VarB.q(emvVar, 8, ql9.a, d11);
        }
        if (bl5VarB.e(emvVar) || txbVar2 != null) {
            bl5VarB.q(emvVar, 9, bke.a, txbVar2);
        }
        if (bl5VarB.e(emvVar) || txbVar != null) {
            bl5VarB.q(emvVar, 10, bke.a, txbVar);
        }
        if (bl5VarB.e(emvVar) || d10 != null) {
            bl5VarB.q(emvVar, 11, ql9.a, d10);
        }
        if (bl5VarB.e(emvVar) || d9 != 0) {
            bl5VarB.q(emvVar, 12, ql9.a, d9);
        }
        if (bl5VarB.e(emvVar) || d8 != 0) {
            bl5VarB.q(emvVar, 13, ql9.a, d8);
        }
        if (bl5VarB.e(emvVar) || d7 != null) {
            bl5VarB.q(emvVar, 14, ql9.a, d7);
        }
        if (bl5VarB.e(emvVar) || str11 != null) {
            bl5VarB.q(emvVar, 15, gdx.a, str11);
        }
        if (bl5VarB.e(emvVar) || num9 != null) {
            bl5VarB.q(emvVar, 16, sug.a, num9);
        }
        if (bl5VarB.e(emvVar) || d6 != null) {
            bl5VarB.q(emvVar, 17, ql9.a, d6);
        }
        if (bl5VarB.e(emvVar) || num8 != null) {
            bl5VarB.q(emvVar, 18, sug.a, num8);
        }
        if (bl5VarB.e(emvVar) || str10 != null) {
            bl5VarB.q(emvVar, 19, gdx.a, str10);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 20, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || list2 != null) {
            bl5VarB.q(emvVar, 21, (egh) xvhVarArr[21].getValue(), list2);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 22, (egh) xvhVarArr[22].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || num7 != null) {
            bl5VarB.q(emvVar, 23, sug.a, num7);
        }
        if (bl5VarB.e(emvVar) || d5 != null) {
            bl5VarB.q(emvVar, 24, ql9.a, d5);
        }
        if (bl5VarB.e(emvVar) || d4 != null) {
            bl5VarB.q(emvVar, 25, ql9.a, d4);
        }
        if (bl5VarB.e(emvVar) || d3 != null) {
            bl5VarB.q(emvVar, 26, ql9.a, d3);
        }
        if (bl5VarB.e(emvVar) || d2 != null) {
            bl5VarB.q(emvVar, 27, ql9.a, d2);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 28, ql9.a, d);
        }
        if (bl5VarB.e(emvVar) || str9 != null) {
            bl5VarB.q(emvVar, 29, gdx.a, str9);
        }
        if (bl5VarB.e(emvVar) || str8 != null) {
            bl5VarB.q(emvVar, 30, gdx.a, str8);
        }
        if (bl5VarB.e(emvVar) || num6 != null) {
            bl5VarB.q(emvVar, 31, sug.a, num6);
        }
        if (bl5VarB.e(emvVar) || num5 != null) {
            bl5VarB.q(emvVar, 32, sug.a, num5);
        }
        if (bl5VarB.e(emvVar) || num4 != null) {
            bl5VarB.q(emvVar, 33, sug.a, num4);
        }
        if (bl5VarB.e(emvVar) || str7 != null) {
            bl5VarB.q(emvVar, 34, gdx.a, str7);
        }
        if (bl5VarB.e(emvVar) || str6 != null) {
            bl5VarB.q(emvVar, 35, gdx.a, str6);
        }
        if (bl5VarB.e(emvVar) || num3 != null) {
            bl5VarB.q(emvVar, 36, sug.a, num3);
        }
        if (bl5VarB.e(emvVar) || str5 != null) {
            bl5VarB.q(emvVar, 37, gdx.a, str5);
        }
        if (bl5VarB.e(emvVar) || num2 != null) {
            bl5VarB.q(emvVar, 38, sug.a, num2);
        }
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 39, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 40, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 41, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 42, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 43, gdx.a, str);
        }
        if (!bl5VarB.e(emvVar)) {
            mybVar = mybVar2;
            if (mybVar.S != null) {
            }
            if (bl5VarB.e(emvVar) || mybVar.T != null) {
                bl5VarB.q(emvVar, 45, gdx.a, mybVar.T);
            }
            if (bl5VarB.e(emvVar) || mybVar.U != null) {
                bl5VarB.q(emvVar, 46, ig3.a, mybVar.U);
            }
            if (bl5VarB.e(emvVar) || mybVar.V != null) {
                bl5VarB.q(emvVar, 47, (egh) xvhVarArr[47].getValue(), mybVar.V);
            }
            if (bl5VarB.e(emvVar) || mybVar.W != null) {
                bl5VarB.q(emvVar, 48, (egh) xvhVarArr[48].getValue(), mybVar.W);
            }
            if (bl5VarB.e(emvVar) || mybVar.X != null) {
                bl5VarB.q(emvVar, 49, o9h.a, mybVar.X);
            }
            if (bl5VarB.e(emvVar) || mybVar.Y != null) {
                bl5VarB.q(emvVar, 50, o9h.a, mybVar.Y);
            }
            if (bl5VarB.e(emvVar) || mybVar.Z != null) {
                bl5VarB.q(emvVar, 51, ojj.a, mybVar.Z);
            }
            if (bl5VarB.e(emvVar) || mybVar.a0 != null) {
                bl5VarB.q(emvVar, 52, xxb.a, mybVar.a0);
            }
            bl5VarB.a(emvVar);
        }
        mybVar = mybVar2;
        bl5VarB.q(emvVar, 44, gdx.a, mybVar.S);
        if (bl5VarB.e(emvVar)) {
            bl5VarB.q(emvVar, 45, gdx.a, mybVar.T);
        } else {
            bl5VarB.q(emvVar, 45, gdx.a, mybVar.T);
        }
        if (bl5VarB.e(emvVar)) {
            bl5VarB.q(emvVar, 46, ig3.a, mybVar.U);
        } else {
            bl5VarB.q(emvVar, 46, ig3.a, mybVar.U);
        }
        if (bl5VarB.e(emvVar)) {
            bl5VarB.q(emvVar, 47, (egh) xvhVarArr[47].getValue(), mybVar.V);
        } else {
            bl5VarB.q(emvVar, 47, (egh) xvhVarArr[47].getValue(), mybVar.V);
        }
        if (bl5VarB.e(emvVar)) {
            bl5VarB.q(emvVar, 48, (egh) xvhVarArr[48].getValue(), mybVar.W);
        } else {
            bl5VarB.q(emvVar, 48, (egh) xvhVarArr[48].getValue(), mybVar.W);
        }
        if (bl5VarB.e(emvVar)) {
            bl5VarB.q(emvVar, 49, o9h.a, mybVar.X);
        } else {
            bl5VarB.q(emvVar, 49, o9h.a, mybVar.X);
        }
        if (bl5VarB.e(emvVar)) {
            bl5VarB.q(emvVar, 50, o9h.a, mybVar.Y);
        } else {
            bl5VarB.q(emvVar, 50, o9h.a, mybVar.Y);
        }
        if (bl5VarB.e(emvVar)) {
            bl5VarB.q(emvVar, 51, ojj.a, mybVar.Z);
        } else {
            bl5VarB.q(emvVar, 51, ojj.a, mybVar.Z);
        }
        if (bl5VarB.e(emvVar)) {
            bl5VarB.q(emvVar, 52, xxb.a, mybVar.a0);
        } else {
            bl5VarB.q(emvVar, 52, xxb.a, mybVar.a0);
        }
        bl5VarB.a(emvVar);
    }
}
