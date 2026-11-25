package defpackage;

import android.os.Bundle;
import com.alltrails.trails.gallery.ui.interop.TrailGalleryFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s700 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TrailGalleryFragment c;

    public /* synthetic */ s700(TrailGalleryFragment trailGalleryFragment, byte b) {
        this.b = b;
        this.c = trailGalleryFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        TrailGalleryFragment trailGalleryFragment = this.c;
        switch (b) {
            case 0:
                return trailGalleryFragment.getViewModelFactory();
            case 1:
                Bundle arguments = trailGalleryFragment.getArguments();
                if (arguments != null) {
                    return Long.valueOf(arguments.getLong("TrailGalleryFragment.TrailRemoteId"));
                }
                k530.f("Missing TrailRemoteId arg");
                return null;
            default:
                trailGalleryFragment.requireActivity().getSupportFragmentManager().X();
                return Unit.a;
        }
    }
}
