package com.mapbox.common.movement;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import defpackage.unh;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/app/PendingIntent;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class GoogleActivityRecognition$activityUpdatesPendingIntent$2 extends unh implements Function0<PendingIntent> {
    final /* synthetic */ GoogleActivityRecognition this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleActivityRecognition$activityUpdatesPendingIntent$2(GoogleActivityRecognition googleActivityRecognition) {
        super(0);
        this.this$0 = googleActivityRecognition;
    }

    @Override // kotlin.jvm.functions.Function0
    public final PendingIntent invoke() {
        int i = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        Intent intent = new Intent(GoogleActivityRecognition.ACTIVITY_UPDATES_ACTION);
        intent.setPackage(this.this$0.context.getPackageName());
        return PendingIntent.getBroadcast(this.this$0.context, 1000, intent, i);
    }
}
