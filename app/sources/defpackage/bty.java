package defpackage;

import android.content.res.Resources;
import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class bty {
    public static of20 a(cnr cnrVar) {
        cnrVar.getClass();
        if (cnrVar.c.size() == 0) {
            return of20.b;
        }
        List list = cnrVar.c;
        list.getClass();
        return new of20(list);
    }

    public static String b(Resources resources, String str) {
        if ("alltrails".equals(str) || "alltrailsv2_vector".equals(str)) {
            return resources.getString(R.string.tile_type_alltrails_title);
        }
        if ("road_vector".equals(str)) {
            return resources.getString(R.string.tile_type_map_title);
        }
        if ("satellite_vector".equals(str)) {
            return resources.getString(R.string.tile_type_satellite_title);
        }
        if ("topo_vector".equals(str)) {
            return resources.getString(R.string.tile_type_topo_title);
        }
        if ("worldparks_vector".equals(str)) {
            return resources.getString(R.string.tile_type_world_parks);
        }
        if ("osm_vector".equals(str)) {
            return resources.getString(R.string.tile_type_osm_title);
        }
        if ("ocm_vector".equals(str)) {
            return resources.getString(R.string.tile_type_ocm_title);
        }
        if ("worldtopo_vector".equals(str)) {
            return resources.getString(R.string.tile_type_world_topo_title);
        }
        if ("ign-plan".equals(str)) {
            return resources.getString(R.string.tile_type_ign_plan_title);
        }
        if ("ign-scan25".equals(str)) {
            return resources.getString(R.string.tile_type_ign_scan25_title);
        }
        if ("os-gb".equals(str)) {
            return resources.getString(R.string.tile_type_os_gb_title);
        }
        return null;
    }

    public static final hog c(zng zngVar) {
        return new hog(zngVar.a, zngVar.b, zngVar.c, zngVar.d);
    }

    public static final double d(long j) {
        return ((j >>> 11) * 2048.0d) + (j & 2047);
    }

    public static final String e(int i, long j) {
        if (j >= 0) {
            String string = Long.toString(j, CharsKt.checkRadix(i));
            string.getClass();
            return string;
        }
        long j2 = i;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        StringBuilder sb = new StringBuilder();
        String string2 = Long.toString(j3, CharsKt.checkRadix(i));
        string2.getClass();
        sb.append(string2);
        String string3 = Long.toString(j4, CharsKt.checkRadix(i));
        string3.getClass();
        sb.append(string3);
        return sb.toString();
    }
}
