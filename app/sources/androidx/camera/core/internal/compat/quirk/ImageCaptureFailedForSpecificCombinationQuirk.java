package androidx.camera.core.internal.compat.quirk;

import defpackage.dbg;
import defpackage.h4r;
import defpackage.iq10;
import defpackage.mq10;
import defpackage.oq10;
import defpackage.tur;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ImageCaptureFailedForSpecificCombinationQuirk implements tur {
    public static final HashSet a = new HashSet(Arrays.asList("pixel 4a", "pixel 4a (5g)", "pixel 5", "pixel 5a"));

    public static boolean b(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.size() == 3) {
            Iterator it = linkedHashSet.iterator();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            while (it.hasNext()) {
                iq10 iq10Var = (iq10) it.next();
                if (iq10Var instanceof h4r) {
                    z = true;
                } else if (iq10Var instanceof dbg) {
                    z3 = true;
                } else if (iq10Var.h.e(mq10.g1)) {
                    z2 = iq10Var.h.S() == oq10.VIDEO_CAPTURE;
                }
            }
            if (z && z2 && z3) {
                return true;
            }
        }
        return false;
    }
}
