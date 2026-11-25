package defpackage;

import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class luz extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ TrailDetailsFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ luz(TrailDetailsFragment trailDetailsFragment, byte b) {
        super(0);
        this.h = b;
        this.i = trailDetailsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        return this.i;
    }
}
