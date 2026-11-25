package com.google.android.filament.utils;

import android.view.MotionEvent;
import android.view.View;
import defpackage.d6e;
import defpackage.ln1;
import defpackage.wra;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u001f B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\b\u0010\u001e\u001a\u00020\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/google/android/filament/utils/GestureDetector;", "", "view", "Landroid/view/View;", "manipulator", "Lcom/google/android/filament/utils/Manipulator;", "<init>", "(Landroid/view/View;Lcom/google/android/filament/utils/Manipulator;)V", "currentGesture", "Lcom/google/android/filament/utils/GestureDetector$Gesture;", "previousTouch", "Lcom/google/android/filament/utils/GestureDetector$TouchPair;", "tentativePanEvents", "Ljava/util/ArrayList;", "tentativeOrbitEvents", "tentativeZoomEvents", "kGestureConfidenceCount", "", "kPanConfidenceDistance", "kZoomConfidenceDistance", "kZoomSpeed", "", "onTouchEvent", "", "event", "Landroid/view/MotionEvent;", "endGesture", "isOrbitGesture", "", "isPanGesture", "isZoomGesture", "Gesture", "TouchPair", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GestureDetector {
    private Gesture currentGesture;
    private final int kGestureConfidenceCount;
    private final int kPanConfidenceDistance;
    private final int kZoomConfidenceDistance;
    private final float kZoomSpeed;
    private final Manipulator manipulator;
    private TouchPair previousTouch;
    private final ArrayList<TouchPair> tentativeOrbitEvents;
    private final ArrayList<TouchPair> tentativePanEvents;
    private final ArrayList<TouchPair> tentativeZoomEvents;
    private final View view;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/filament/utils/GestureDetector$Gesture;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "ORBIT", "PAN", "ZOOM", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum Gesture {
        NONE,
        ORBIT,
        PAN,
        ZOOM;

        private static final /* synthetic */ wra $ENTRIES = ln1.O(values());

        public static wra getEntries() {
            return $ENTRIES;
        }
    }

    public GestureDetector(View view, Manipulator manipulator) {
        view.getClass();
        manipulator.getClass();
        this.view = view;
        this.manipulator = manipulator;
        this.currentGesture = Gesture.NONE;
        this.previousTouch = new TouchPair();
        this.tentativePanEvents = new ArrayList<>();
        this.tentativeOrbitEvents = new ArrayList<>();
        this.tentativeZoomEvents = new ArrayList<>();
        this.kGestureConfidenceCount = 2;
        this.kPanConfidenceDistance = 4;
        this.kZoomConfidenceDistance = 10;
        this.kZoomSpeed = 0.1f;
    }

    private final void endGesture() {
        this.tentativePanEvents.clear();
        this.tentativeOrbitEvents.clear();
        this.tentativeZoomEvents.clear();
        this.currentGesture = Gesture.NONE;
        this.manipulator.grabEnd();
    }

    private final boolean isOrbitGesture() {
        return this.tentativeOrbitEvents.size() > this.kGestureConfidenceCount;
    }

    private final boolean isPanGesture() {
        if (this.tentativePanEvents.size() <= this.kGestureConfidenceCount) {
            return false;
        }
        Float2 midpoint = ((TouchPair) CollectionsKt.U(this.tentativePanEvents)).getMidpoint();
        Float2 midpoint2 = ((TouchPair) CollectionsKt.d0(this.tentativePanEvents)).getMidpoint();
        Float2 float2 = new Float2(midpoint.getX() - midpoint2.getX(), midpoint.getY() - midpoint2.getY());
        return ((float) Math.sqrt((double) ((float2.getY() * float2.getY()) + (float2.getX() * float2.getX())))) > ((float) this.kPanConfidenceDistance);
    }

    private final boolean isZoomGesture() {
        if (this.tentativeZoomEvents.size() <= this.kGestureConfidenceCount) {
            return false;
        }
        return Math.abs(((TouchPair) CollectionsKt.d0(this.tentativeZoomEvents)).getSeparation() - ((TouchPair) CollectionsKt.U(this.tentativeZoomEvents)).getSeparation()) > ((float) this.kZoomConfidenceDistance);
    }

    public final void onTouchEvent(MotionEvent event) {
        event.getClass();
        TouchPair touchPair = new TouchPair(event, this.view.getHeight());
        int actionMasked = event.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if ((event.getPointerCount() != 1 && this.currentGesture == Gesture.ORBIT) || ((event.getPointerCount() != 2 && this.currentGesture == Gesture.PAN) || (event.getPointerCount() != 2 && this.currentGesture == Gesture.ZOOM))) {
                    endGesture();
                    return;
                }
                Gesture gesture = this.currentGesture;
                Gesture gesture2 = Gesture.ZOOM;
                if (gesture == gesture2) {
                    this.manipulator.scroll(touchPair.getX(), touchPair.getY(), (this.previousTouch.getSeparation() - touchPair.getSeparation()) * this.kZoomSpeed);
                    this.previousTouch = touchPair;
                    return;
                }
                if (gesture != Gesture.NONE) {
                    this.manipulator.grabUpdate(touchPair.getX(), touchPair.getY());
                    return;
                }
                if (event.getPointerCount() == 1) {
                    this.tentativeOrbitEvents.add(touchPair);
                }
                if (event.getPointerCount() == 2) {
                    this.tentativePanEvents.add(touchPair);
                    this.tentativeZoomEvents.add(touchPair);
                }
                if (isOrbitGesture()) {
                    this.manipulator.grabBegin(touchPair.getX(), touchPair.getY(), false);
                    this.currentGesture = Gesture.ORBIT;
                    return;
                } else if (isZoomGesture()) {
                    this.currentGesture = gesture2;
                    this.previousTouch = touchPair;
                    return;
                } else {
                    if (isPanGesture()) {
                        this.manipulator.grabBegin(touchPair.getX(), touchPair.getY(), true);
                        this.currentGesture = Gesture.PAN;
                        return;
                    }
                    return;
                }
            }
            if (actionMasked != 3) {
                return;
            }
        }
        endGesture();
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB\t\b\u0016¢\u0006\u0004\b\u0007\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J'\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0006HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000fR\u0011\u0010\u001e\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010 \u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b!\u0010\u0015¨\u0006,"}, d2 = {"Lcom/google/android/filament/utils/GestureDetector$TouchPair;", "", "pt0", "Lcom/google/android/filament/utils/Float2;", "pt1", "count", "", "<init>", "(Lcom/google/android/filament/utils/Float2;Lcom/google/android/filament/utils/Float2;I)V", "()V", "me", "Landroid/view/MotionEvent;", "height", "(Landroid/view/MotionEvent;I)V", "getPt0", "()Lcom/google/android/filament/utils/Float2;", "setPt0", "(Lcom/google/android/filament/utils/Float2;)V", "getPt1", "setPt1", "getCount", "()I", "setCount", "(I)V", "separation", "", "getSeparation", "()F", "midpoint", "getMidpoint", "x", "getX", "y", "getY", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class TouchPair {
        private int count;
        private Float2 pt0;
        private Float2 pt1;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public TouchPair(MotionEvent motionEvent, int i) {
            this();
            motionEvent.getClass();
            if (motionEvent.getPointerCount() >= 1) {
                Float2 float2 = new Float2(motionEvent.getX(0), i - motionEvent.getY(0));
                this.pt0 = float2;
                this.pt1 = float2;
                this.count++;
            }
            if (motionEvent.getPointerCount() >= 2) {
                this.pt1 = new Float2(motionEvent.getX(1), i - motionEvent.getY(1));
                this.count++;
            }
        }

        public static /* synthetic */ TouchPair copy$default(TouchPair touchPair, Float2 float2, Float2 float3, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                float2 = touchPair.pt0;
            }
            if ((i2 & 2) != 0) {
                float3 = touchPair.pt1;
            }
            if ((i2 & 4) != 0) {
                i = touchPair.count;
            }
            return touchPair.copy(float2, float3, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Float2 getPt0() {
            return this.pt0;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Float2 getPt1() {
            return this.pt1;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        public final TouchPair copy(Float2 pt0, Float2 pt1, int count) {
            pt0.getClass();
            pt1.getClass();
            return new TouchPair(pt0, pt1, count);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TouchPair)) {
                return false;
            }
            TouchPair touchPair = (TouchPair) other;
            return Intrinsics.f(this.pt0, touchPair.pt0) && Intrinsics.f(this.pt1, touchPair.pt1) && this.count == touchPair.count;
        }

        public final int getCount() {
            return this.count;
        }

        public final Float2 getMidpoint() {
            Float2 float2 = this.pt0;
            Float2 float3 = this.pt1;
            float x = float2.getX();
            float x2 = float3.getX() * 0.5f;
            float y = float2.getY();
            return new Float2(x2 + (x * 0.5f), (float3.getY() * 0.5f) + (y * 0.5f));
        }

        public final Float2 getPt0() {
            return this.pt0;
        }

        public final Float2 getPt1() {
            return this.pt1;
        }

        public final float getSeparation() {
            Float2 float2 = this.pt0;
            Float2 float3 = this.pt1;
            Float2 float4 = new Float2(float2.getX() - float3.getX(), float2.getY() - float3.getY());
            return (float) Math.sqrt((float4.getY() * float4.getY()) + (float4.getX() * float4.getX()));
        }

        public final int getX() {
            return (int) getMidpoint().getX();
        }

        public final int getY() {
            return (int) getMidpoint().getY();
        }

        public int hashCode() {
            return Integer.hashCode(this.count) + ((this.pt1.hashCode() + (this.pt0.hashCode() * 31)) * 31);
        }

        public final void setCount(int i) {
            this.count = i;
        }

        public final void setPt0(Float2 float2) {
            float2.getClass();
            this.pt0 = float2;
        }

        public final void setPt1(Float2 float2) {
            float2.getClass();
            this.pt1 = float2;
        }

        public String toString() {
            Float2 float2 = this.pt0;
            Float2 float3 = this.pt1;
            int i = this.count;
            StringBuilder sb = new StringBuilder("TouchPair(pt0=");
            sb.append(float2);
            sb.append(", pt1=");
            sb.append(float3);
            sb.append(", count=");
            return d6e.q(sb, ")", i);
        }

        public TouchPair() {
            this(new Float2(0.0f), new Float2(0.0f), 0);
        }

        public TouchPair(Float2 float2, Float2 float3, int i) {
            float2.getClass();
            float3.getClass();
            this.pt0 = float2;
            this.pt1 = float3;
            this.count = i;
        }
    }
}
