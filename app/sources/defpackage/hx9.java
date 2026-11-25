package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hx9 implements gx9 {
    public final Object a;

    public hx9(Object obj) {
        this.a = (DynamicRangeProfiles) obj;
    }

    public static hx9 d(g24 g24Var) {
        DynamicRangeProfiles dynamicRangeProfilesF;
        int i = Build.VERSION.SDK_INT;
        hx9 hx9Var = null;
        if (i >= 33 && (dynamicRangeProfilesF = dx9.f(g24Var.a(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES))) != null) {
            oo3.D("DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.", i >= 33);
            hx9Var = new hx9((gx9) new hx9(dynamicRangeProfilesF));
        }
        return hx9Var == null ? ix9.a : hx9Var;
    }

    public static Set e(Set set) {
        if (set.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long jLongValue = l.longValue();
            cx9 cx9Var = (cx9) ex9.a.get(l);
            if (cx9Var == null) {
                chj.c0("DynamicRangesCompatApi33Impl", "Dynamic range profile cannot be converted to a DynamicRange object: " + jLongValue);
            }
            if (cx9Var != null) {
                hashSet.add(cx9Var);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // defpackage.gx9
    public Set a() {
        return e(((DynamicRangeProfiles) this.a).getSupportedProfiles());
    }

    @Override // defpackage.gx9
    public DynamicRangeProfiles b() {
        return (DynamicRangeProfiles) this.a;
    }

    @Override // defpackage.gx9
    public Set c(cx9 cx9Var) {
        Object obj = this.a;
        Long lA = ex9.a(cx9Var, (DynamicRangeProfiles) obj);
        oo3.w("DynamicRange is not supported: " + cx9Var, lA != null);
        return e(((DynamicRangeProfiles) obj).getProfileCaptureRequestConstraints(lA.longValue()));
    }

    public hx9(gx9 gx9Var) {
        this.a = gx9Var;
    }
}
