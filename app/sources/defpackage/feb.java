package defpackage;

import com.alltrails.alltrails.ui.homepage.HomepageState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class feb {
    public static final ai0 a(HomepageState homepageState) {
        homepageState.getClass();
        if ((homepageState instanceof HomepageState.InputMode) || (homepageState instanceof HomepageState.HybridListResults)) {
            return ai0.List;
        }
        if (Intrinsics.f(homepageState, HomepageState.Default.c) || Intrinsics.f(homepageState, HomepageState.HybridSplitResults.c)) {
            return ai0.SplitView;
        }
        if (Intrinsics.f(homepageState, HomepageState.HybridMapResults.c)) {
            return ai0.Map;
        }
        k530.a();
        return null;
    }
}
