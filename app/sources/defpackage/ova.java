package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ova extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ vva i;
    public final /* synthetic */ nva j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ova(vva vvaVar, nva nvaVar, byte b) {
        super(0);
        this.h = b;
        this.i = vvaVar;
        this.j = nvaVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        nva nvaVar = this.j;
        vva vvaVar = this.i;
        switch (b) {
            case 0:
                return "Bucketing segment " + vvaVar + " with target " + nvaVar;
            default:
                return "Evaluating segment " + vvaVar + " with target " + nvaVar + CoreConstants.DOT;
        }
    }
}
