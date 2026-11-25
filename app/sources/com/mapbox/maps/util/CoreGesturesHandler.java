package com.mapbox.maps.util;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.mapbox.maps.MapCenterAltitudeMode;
import com.mapbox.maps.threading.AnimationThreadController;
import defpackage.frj;
import defpackage.unh;
import defpackage.xdk;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/mapbox/maps/util/CoreGesturesHandler;", "", "Lxdk;", "mapTransformDelegate", "Lfrj;", "mapCameraManagerDelegate", "<init>", "(Lxdk;Lfrj;)V", "", "isSetCenterAltitudeModeNeeded", "()Z", "", "notifyCoreGestureStarted", "()V", "notifyCoreTouchEnded", "Lxdk;", "Lfrj;", "gestureAnimationStarted", "Z", "gestureStarted", "Lcom/mapbox/maps/MapCenterAltitudeMode;", "cachedCenterAltitudeMode", "Lcom/mapbox/maps/MapCenterAltitudeMode;", "Landroid/animation/AnimatorListenerAdapter;", "coreGestureAnimatorHandler", "Landroid/animation/AnimatorListenerAdapter;", "getCoreGestureAnimatorHandler", "()Landroid/animation/AnimatorListenerAdapter;", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CoreGesturesHandler {
    private MapCenterAltitudeMode cachedCenterAltitudeMode;
    private final AnimatorListenerAdapter coreGestureAnimatorHandler;
    private boolean gestureAnimationStarted;
    private boolean gestureStarted;
    private final frj mapCameraManagerDelegate;
    private final xdk mapTransformDelegate;

    public CoreGesturesHandler(xdk xdkVar, frj frjVar) {
        xdkVar.getClass();
        frjVar.getClass();
        this.mapTransformDelegate = xdkVar;
        this.mapCameraManagerDelegate = frjVar;
        this.cachedCenterAltitudeMode = frjVar.getCenterAltitudeMode();
        this.coreGestureAnimatorHandler = new AnimatorListenerAdapter() { // from class: com.mapbox.maps.util.CoreGesturesHandler$coreGestureAnimatorHandler$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                animation.getClass();
                super.onAnimationEnd(animation);
                AnimationThreadController.INSTANCE.postOnMainThread(new CoreGesturesHandler$coreGestureAnimatorHandler$1$onAnimationEnd$1(this.this$0));
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                animation.getClass();
                super.onAnimationStart(animation);
                AnimationThreadController.INSTANCE.postOnMainThread(new CoreGesturesHandler$coreGestureAnimatorHandler$1$onAnimationStart$1(this.this$0));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSetCenterAltitudeModeNeeded() {
        return this.cachedCenterAltitudeMode != MapCenterAltitudeMode.SEA;
    }

    public final AnimatorListenerAdapter getCoreGestureAnimatorHandler() {
        return this.coreGestureAnimatorHandler;
    }

    public final void notifyCoreGestureStarted() {
        if (this.gestureStarted) {
            return;
        }
        AnimationThreadController.INSTANCE.postOnMainThread(new AnonymousClass1());
    }

    public final void notifyCoreTouchEnded() {
        if (!this.gestureStarted || this.gestureAnimationStarted) {
            return;
        }
        AnimationThreadController.INSTANCE.postOnMainThread(new C03201());
    }

    /* JADX INFO: renamed from: com.mapbox.maps.util.CoreGesturesHandler$notifyCoreTouchEnded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C03201 extends unh implements Function0<Unit> {
        public C03201() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m388invoke() {
            if (CoreGesturesHandler.this.isSetCenterAltitudeModeNeeded()) {
                CoreGesturesHandler.this.mapCameraManagerDelegate.setCenterAltitudeMode(CoreGesturesHandler.this.cachedCenterAltitudeMode);
            }
            CoreGesturesHandler.this.mapTransformDelegate.setGestureInProgress(false);
            CoreGesturesHandler.this.gestureStarted = false;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m388invoke();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.maps.util.CoreGesturesHandler$notifyCoreGestureStarted$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class AnonymousClass1 extends unh implements Function0<Unit> {
        public AnonymousClass1() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m387invoke() {
            CoreGesturesHandler coreGesturesHandler = CoreGesturesHandler.this;
            coreGesturesHandler.cachedCenterAltitudeMode = coreGesturesHandler.mapCameraManagerDelegate.getCenterAltitudeMode();
            CoreGesturesHandler.this.gestureStarted = true;
            CoreGesturesHandler.this.mapTransformDelegate.setGestureInProgress(true);
            if (CoreGesturesHandler.this.isSetCenterAltitudeModeNeeded()) {
                CoreGesturesHandler.this.mapCameraManagerDelegate.setCenterAltitudeMode(MapCenterAltitudeMode.SEA);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m387invoke();
            return Unit.a;
        }
    }
}
