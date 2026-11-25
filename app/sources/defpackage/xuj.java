package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xuj extends AnimatorListenerAdapter {
    public final /* synthetic */ MapDisplayFragment a;

    public xuj(MapDisplayFragment mapDisplayFragment) {
        this.a = mapDisplayFragment;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        MapDisplayFragment mapDisplayFragment = this.a;
        vhl vhlVar = mapDisplayFragment._isFlyingTo;
        Boolean bool = Boolean.FALSE;
        e6x e6xVar = (e6x) vhlVar;
        e6xVar.getClass();
        e6xVar.m(null, bool);
        mapDisplayFragment.cameraChangeSubject.g(Unit.a);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        animator.getClass();
        vhl vhlVar = this.a._isFlyingTo;
        Boolean bool = Boolean.TRUE;
        e6x e6xVar = (e6x) vhlVar;
        e6xVar.getClass();
        e6xVar.m(null, bool);
    }
}
