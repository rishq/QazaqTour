package com.mapbox.common.movement;

import com.google.android.gms.location.ActivityTransition;
import defpackage.iz4;
import defpackage.jz4;
import defpackage.unh;
import defpackage.xm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/google/android/gms/location/ActivityTransition;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class GoogleActivityRecognition$Companion$TRANSITION_API_MONITORING_TYPES$2 extends unh implements Function0<List<? extends ActivityTransition>> {
    public static final GoogleActivityRecognition$Companion$TRANSITION_API_MONITORING_TYPES$2 INSTANCE = new GoogleActivityRecognition$Companion$TRANSITION_API_MONITORING_TYPES$2();

    public GoogleActivityRecognition$Companion$TRANSITION_API_MONITORING_TYPES$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final List<ActivityTransition> invoke() {
        List listJ = iz4.j(0, 2, 8, 7, 1, 3);
        ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            xm xmVar = new xm((byte) 0);
            xmVar.d(iIntValue);
            xmVar.c();
            arrayList.add(xmVar.a());
        }
        return arrayList;
    }
}
