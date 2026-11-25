package defpackage;

import com.alltrails.alltrails.R;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zu1 {
    public static final Set b;
    public final f18 a;

    static {
        uvp uvpVar = uvp.CAMERA;
        bpy bpyVar = new bpy(R.string.poi_camera_permission_title);
        bpy bpyVar2 = new bpy(R.string.poi_camera_permission_description);
        mx8 mx8Var = mx8.a;
        b = w52.a0(new ajl[]{new ajl(uvpVar, new zil(bpyVar, bpyVar2, new bpy(R.string.poi_dialog_allow_cta), ax8.o), new yil(new bpy(R.string.poi_camera_permission_title), new bpy(R.string.poi_camera_permission_description))), new ajl(uvp.ACCESS_FINE_LOCATION, new zil(new bpy(R.string.poi_location_permission_title), new bpy(R.string.poi_location_permission_description), new bpy(R.string.poi_dialog_allow_while_using_app_cta), cx8.q), new yil(new bpy(R.string.poi_location_permission_title), new bpy(R.string.poi_location_permission_description)))});
    }

    public zu1(f18 f18Var) {
        f18Var.getClass();
        this.a = f18Var;
    }
}
