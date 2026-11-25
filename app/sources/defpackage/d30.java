package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import com.alltrails.alltrails.R;
import com.mapbox.common.MapboxServices;
import java.io.File;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d30 {
    public final Context a;
    public final g0r b;
    public final bwp c;
    public final bgn d;
    public final c30 e;

    public d30(Context context, g0r g0rVar, bwp bwpVar, bgn bgnVar, v78 v78Var) {
        g0rVar.getClass();
        bgnVar.getClass();
        v78Var.getClass();
        this.a = context;
        this.b = g0rVar;
        this.c = bwpVar;
        this.d = bgnVar;
        this.e = v78Var;
    }

    public final void a(int i, int i2, long j) {
        String[] list;
        g0r g0rVar = this.b;
        Context context = this.a;
        hvp hvpVar = new hvp("AllTrailsUpgradeHandler", "handleUpgrade");
        y.a("AllTrailsUpgradeHandler", "Performing upgrade tasks between version " + i + " and " + i2);
        if (i < 2513 && j != -1) {
            ((v78) this.e).Q(j, 0L, MapboxServices.MAPS);
        }
        try {
            String string = context.getResources().getString(R.string.v_7_2_0_version_code);
            string.getClass();
            if (i <= Integer.parseInt(string)) {
                bwp bwpVar = this.c;
                y.e("PermissionManager", "Resetting hasCheckedForPermission for permission " + bwpVar.b.getPermissionString());
                bwpVar.d(false);
            }
        } catch (Exception e) {
            y.b("AllTrailsUpgradeHandler", "Unable to determine if location permission needs reset", e);
        }
        try {
            String string2 = context.getResources().getString(R.string.v_7_6_0_version_code);
            string2.getClass();
            if (i <= Integer.parseInt(string2)) {
                ln1.D0(ln1.R(new qin(qgn.t(iz4.f("trailImageCache", "mapImageCache", "imageCache")), new pe(new o1(this, hvpVar, (byte) 6), (byte) 3), (byte) 0)), "AllTrailsUpgradeHandler", "Error deleting cache directories", null, new b30(hvpVar, (byte) 0), 4);
                if (Build.VERSION.SDK_INT >= 29) {
                    hvpVar.e("Migrating photos");
                    File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
                    if (externalFilesDir == null) {
                        externalFilesDir = null;
                    }
                    if (externalFilesDir != null && !externalFilesDir.exists() && !externalFilesDir.mkdirs()) {
                        y.c("CameraUtil", "Cannot create album storage dir", true);
                    }
                    if (externalFilesDir == null || (list = externalFilesDir.list()) == null) {
                        list = new String[0];
                    }
                    hvpVar.e("Found " + list.length + " photos to migrate");
                    int length = list.length;
                    for (int i3 = 0; i3 < length; i3++) {
                        File file = new File(externalFilesDir, list[i3]);
                        w7.d(context, file);
                        hvpVar.e("Migrated photo " + file);
                    }
                    hvpVar.e("Migrating photos complete");
                }
            }
        } catch (Exception e2) {
            y.b("AllTrailsUpgradeHandler", "Unable to determine if location permission needs reset", e2);
        }
        try {
            String string3 = context.getResources().getString(R.string.v_11_1_6_version_code);
            string3.getClass();
            if (i <= Integer.parseInt(string3) && !g0rVar.a.getBoolean("ALLTRAILS_CACHE_CLEARED_11_2", false)) {
                hvpVar.e("Clearing AllTrails tile layer cache");
                bgn bgnVar = this.d;
                List listC = a.c("alltrailsv2_vector");
                bgnVar.getClass();
                listC.getClass();
                ln1.A0(new de5(new qoi(bgnVar, listC, (byte) 16), (byte) 1).k(tvu.a), "AllTrailsUpgradeHandler", "Error clearing AllTrails tile cache", new u8(hvpVar, (byte) 11));
                g0rVar.h("ALLTRAILS_CACHE_CLEARED_11_2", true);
            }
        } catch (Exception e3) {
            y.b("AllTrailsUpgradeHandler", "Error clearing AllTrails tile cache", e3);
        }
        hvpVar.b("");
    }
}
