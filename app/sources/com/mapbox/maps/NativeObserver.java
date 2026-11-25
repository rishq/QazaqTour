package com.mapbox.maps;

import com.mapbox.common.Cancelable;
import defpackage.afx;
import defpackage.e7o;
import defpackage.f7o;
import defpackage.g7o;
import defpackage.gtw;
import defpackage.h7o;
import defpackage.i1f;
import defpackage.i6o;
import defpackage.i7o;
import defpackage.j5k;
import defpackage.j6o;
import defpackage.j7o;
import defpackage.k5k;
import defpackage.k7o;
import defpackage.m4o;
import defpackage.p1t;
import defpackage.p310;
import defpackage.p5o;
import defpackage.pex;
import defpackage.q5o;
import defpackage.qex;
import defpackage.qsy;
import defpackage.r1t;
import defpackage.r5o;
import defpackage.rqk;
import defpackage.unh;
import defpackage.v39;
import defpackage.vsw;
import defpackage.wsw;
import defpackage.xsw;
import defpackage.yll;
import defpackage.zex;
import defpackage.zll;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¼\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u0004µ\u0001¶\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\b2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b$\u0010#J\u0017\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b)\u0010(J\u0017\u0010,\u001a\u00020\b2\u0006\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\b2\u0006\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b.\u0010-J\u0017\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020/H\u0007¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\b2\u0006\u00100\u001a\u00020/H\u0007¢\u0006\u0004\b3\u00102J\u0017\u00106\u001a\u00020\b2\u0006\u00105\u001a\u000204H\u0007¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\b2\u0006\u00105\u001a\u000204H\u0007¢\u0006\u0004\b8\u00107J\u0017\u0010;\u001a\u00020\b2\u0006\u0010:\u001a\u000209H\u0007¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\b2\u0006\u0010:\u001a\u000209H\u0007¢\u0006\u0004\b=\u0010<J\u0017\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020>H\u0007¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\b2\u0006\u0010?\u001a\u00020>H\u0007¢\u0006\u0004\bB\u0010AJ\u0017\u0010E\u001a\u00020\b2\u0006\u0010D\u001a\u00020CH\u0007¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\b2\u0006\u0010D\u001a\u00020CH\u0007¢\u0006\u0004\bG\u0010FJ3\u0010M\u001a\u00020L2\u0006\u0010I\u001a\u00020H2\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010J2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bM\u0010NJ)\u0010Q\u001a\u00020L2\u0006\u0010P\u001a\u00020O2\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010JH\u0007¢\u0006\u0004\bQ\u0010RJ3\u0010V\u001a\u00020L2\u0006\u0010T\u001a\u00020S2\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010J2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\f¢\u0006\u0004\bV\u0010WJ3\u0010[\u001a\u00020L2\u0006\u0010Y\u001a\u00020X2\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010J2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b[\u0010\\J3\u0010`\u001a\u00020L2\u0006\u0010^\u001a\u00020]2\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010J2\n\b\u0002\u0010_\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b`\u0010aJ3\u0010e\u001a\u00020L2\u0006\u0010c\u001a\u00020b2\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010J2\n\b\u0002\u0010d\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\be\u0010fJ3\u0010j\u001a\u00020L2\u0006\u0010h\u001a\u00020g2\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010J2\n\b\u0002\u0010i\u001a\u0004\u0018\u00010 ¢\u0006\u0004\bj\u0010kJ3\u0010o\u001a\u00020L2\u0006\u0010m\u001a\u00020l2\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010J2\n\b\u0002\u0010n\u001a\u0004\u0018\u00010%¢\u0006\u0004\bo\u0010pJ3\u0010t\u001a\u00020L2\u0006\u0010r\u001a\u00020q2\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010J2\n\b\u0002\u0010s\u001a\u0004\u0018\u00010*¢\u0006\u0004\bt\u0010uJ3\u0010y\u001a\u00020L2\u0006\u0010w\u001a\u00020v2\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010J2\n\b\u0002\u0010x\u001a\u0004\u0018\u00010/¢\u0006\u0004\by\u0010zJ3\u0010~\u001a\u00020L2\u0006\u0010|\u001a\u00020{2\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010J2\n\b\u0002\u0010}\u001a\u0004\u0018\u000104¢\u0006\u0004\b~\u0010\u007fJ9\u0010\u0083\u0001\u001a\u00020L2\b\u0010\u0081\u0001\u001a\u00030\u0080\u00012\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010J2\u000b\b\u0002\u0010\u0082\u0001\u001a\u0004\u0018\u000109¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J9\u0010\u0088\u0001\u001a\u00020L2\b\u0010\u0086\u0001\u001a\u00030\u0085\u00012\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010J2\u000b\b\u0002\u0010\u0087\u0001\u001a\u0004\u0018\u00010>¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J9\u0010\u008d\u0001\u001a\u00020L2\b\u0010\u008b\u0001\u001a\u00030\u008a\u00012\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010J2\u000b\b\u0002\u0010\u008c\u0001\u001a\u0004\u0018\u00010C¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J,\u0010\u0091\u0001\u001a\u00020L2\b\u0010\u0090\u0001\u001a\u00030\u008f\u00012\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010J¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J8\u0010\u0097\u0001\u001a\u00020L2\b\u0010\u0094\u0001\u001a\u00030\u0093\u00012\b\u0010\u0096\u0001\u001a\u00030\u0095\u00012\u0010\b\u0002\u0010K\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010JH\u0007¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u0010\u0010\u0099\u0001\u001a\u00020\b¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0010\u0010\u009b\u0001\u001a\u00020\b¢\u0006\u0006\b\u009b\u0001\u0010\u009a\u0001J\u001a\u0010\u009e\u0001\u001a\u00020\b2\b\u0010\u009d\u0001\u001a\u00030\u009c\u0001¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J0\u0010¤\u0001\u001a\u00020\b2\u0007\u0010 \u0001\u001a\u00020\u00012\u0013\u0010£\u0001\u001a\u000e\u0012\t\u0012\u00070¢\u0001R\u00020\u00000¡\u0001H\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010¦\u0001R\u001e\u0010¨\u0001\u001a\t\u0012\u0004\u0012\u00020]0§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R#\u0010£\u0001\u001a\u000e\u0012\t\u0012\u00070¢\u0001R\u00020\u00000§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010©\u0001R0\u0010«\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020L0ª\u00018\u0000X\u0081\u0004¢\u0006\u0018\n\u0006\b«\u0001\u0010¬\u0001\u0012\u0006\b¯\u0001\u0010\u009a\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001R#\u0010±\u0001\u001a\u000e\u0012\t\u0012\u00070°\u0001R\u00020\u00000§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010©\u0001R0\u0010²\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020L0ª\u00018\u0000X\u0081\u0004¢\u0006\u0018\n\u0006\b²\u0001\u0010¬\u0001\u0012\u0006\b´\u0001\u0010\u009a\u0001\u001a\u0006\b³\u0001\u0010®\u0001¨\u0006·\u0001"}, d2 = {"Lcom/mapbox/maps/NativeObserver;", "", "Lcom/mapbox/maps/NativeMapImpl;", "observable", "<init>", "(Lcom/mapbox/maps/NativeMapImpl;)V", "Lm4o;", "onCameraChangeListener", "", "addOnCameraChangeListener", "(Lm4o;)V", "removeOnCameraChangeListener", "Lr5o;", "onMapLoadedListener", "addOnMapLoadedListener", "(Lr5o;)V", "removeOnMapLoadedListener", "Lp5o;", "onMapIdleListener", "addOnMapIdleListener", "(Lp5o;)V", "removeOnMapIdleListener", "Lq5o;", "onMapLoadErrorListener", "addOnMapLoadErrorListener", "(Lq5o;)V", "removeOnMapLoadErrorListener", "Lk7o;", "onStyleLoadedListener", "addOnStyleLoadedListener", "(Lk7o;)V", "removeOnStyleLoadedListener", "Lh7o;", "onStyleDataLoadedListener", "addOnStyleDataLoadedListener", "(Lh7o;)V", "removeOnStyleDataLoadedListener", "Lf7o;", "onSourceDataLoadedListener", "addOnSourceDataLoadedListener", "(Lf7o;)V", "removeOnSourceDataLoadedListener", "Le7o;", "onSourceAddedListener", "addOnSourceAddedListener", "(Le7o;)V", "removeOnSourceAddedListener", "Lg7o;", "onSourceRemovedListener", "addOnSourceRemovedListener", "(Lg7o;)V", "removeOnSourceRemovedListener", "Li7o;", "onStyleImageMissingListener", "addOnStyleImageMissingListener", "(Li7o;)V", "removeOnStyleImageMissingListener", "Lj7o;", "onStyleImageUnusedListener", "addOnStyleImageUnusedListener", "(Lj7o;)V", "removeOnStyleImageUnusedListener", "Lj6o;", "onRenderFrameStartedListener", "addOnRenderFrameStartedListener", "(Lj6o;)V", "removeOnRenderFrameStartedListener", "Li6o;", "onRenderFrameFinishedListener", "addOnRenderFrameFinishedListener", "(Li6o;)V", "removeOnRenderFrameFinishedListener", "Lcom/mapbox/maps/CameraChangedCallback;", "cameraChangedCallback", "Lkotlin/Function0;", "onCancel", "Lcom/mapbox/common/Cancelable;", "subscribeCameraChanged", "(Lcom/mapbox/maps/CameraChangedCallback;Lkotlin/jvm/functions/Function0;Lm4o;)Lcom/mapbox/common/Cancelable;", "Lcom/mapbox/maps/CameraChangedCoalescedCallback;", "cameraChangedCoalescedCallback", "subscribeCameraChangedCoalesced", "(Lcom/mapbox/maps/CameraChangedCoalescedCallback;Lkotlin/jvm/functions/Function0;)Lcom/mapbox/common/Cancelable;", "Lcom/mapbox/maps/MapLoadedCallback;", "mapLoadedCallback", "mapLoadedListener", "subscribeMapLoaded", "(Lcom/mapbox/maps/MapLoadedCallback;Lkotlin/jvm/functions/Function0;Lr5o;)Lcom/mapbox/common/Cancelable;", "Lcom/mapbox/maps/MapIdleCallback;", "mapIdleCallback", "mapIdleListener", "subscribeMapIdle", "(Lcom/mapbox/maps/MapIdleCallback;Lkotlin/jvm/functions/Function0;Lp5o;)Lcom/mapbox/common/Cancelable;", "Lcom/mapbox/maps/MapLoadingErrorCallback;", "mapLoadingErrorCallback", "mapLoadingErrorListener", "subscribeMapLoadingError", "(Lcom/mapbox/maps/MapLoadingErrorCallback;Lkotlin/jvm/functions/Function0;Lq5o;)Lcom/mapbox/common/Cancelable;", "Lcom/mapbox/maps/StyleLoadedCallback;", "styleLoadedCallback", "styleLoadedListener", "subscribeStyleLoaded", "(Lcom/mapbox/maps/StyleLoadedCallback;Lkotlin/jvm/functions/Function0;Lk7o;)Lcom/mapbox/common/Cancelable;", "Lcom/mapbox/maps/StyleDataLoadedCallback;", "styleDataLoadedCallback", "styleDataLoadedListener", "subscribeStyleDataLoaded", "(Lcom/mapbox/maps/StyleDataLoadedCallback;Lkotlin/jvm/functions/Function0;Lh7o;)Lcom/mapbox/common/Cancelable;", "Lcom/mapbox/maps/SourceDataLoadedCallback;", "sourceDataLoadedCallback", "sourceDataLoadedListener", "subscribeSourceDataLoaded", "(Lcom/mapbox/maps/SourceDataLoadedCallback;Lkotlin/jvm/functions/Function0;Lf7o;)Lcom/mapbox/common/Cancelable;", "Lcom/mapbox/maps/SourceAddedCallback;", "sourceAddedCallback", "sourceAddedListener", "subscribeSourceAdded", "(Lcom/mapbox/maps/SourceAddedCallback;Lkotlin/jvm/functions/Function0;Le7o;)Lcom/mapbox/common/Cancelable;", "Lcom/mapbox/maps/SourceRemovedCallback;", "sourceRemovedCallback", "sourceRemovedListener", "subscribeSourceRemoved", "(Lcom/mapbox/maps/SourceRemovedCallback;Lkotlin/jvm/functions/Function0;Lg7o;)Lcom/mapbox/common/Cancelable;", "Lcom/mapbox/maps/StyleImageMissingCallback;", "styleImageMissingCallback", "styleImageMissingListener", "subscribeStyleImageMissing", "(Lcom/mapbox/maps/StyleImageMissingCallback;Lkotlin/jvm/functions/Function0;Li7o;)Lcom/mapbox/common/Cancelable;", "Lcom/mapbox/maps/StyleImageRemoveUnusedCallback;", "styleImageRemoveUnusedCallback", "styleImageUnusedListener", "subscribeStyleImageRemoveUnused", "(Lcom/mapbox/maps/StyleImageRemoveUnusedCallback;Lkotlin/jvm/functions/Function0;Lj7o;)Lcom/mapbox/common/Cancelable;", "Lcom/mapbox/maps/RenderFrameStartedCallback;", "renderFrameStartedCallback", "renderFrameStarted", "subscribeRenderFrameStarted", "(Lcom/mapbox/maps/RenderFrameStartedCallback;Lkotlin/jvm/functions/Function0;Lj6o;)Lcom/mapbox/common/Cancelable;", "Lcom/mapbox/maps/RenderFrameFinishedCallback;", "renderFrameFinishedCallback", "renderFrameFinishedListener", "subscribeRenderFrameFinished", "(Lcom/mapbox/maps/RenderFrameFinishedCallback;Lkotlin/jvm/functions/Function0;Li6o;)Lcom/mapbox/common/Cancelable;", "Lcom/mapbox/maps/ResourceRequestCallback;", "resourceRequestCallback", "subscribeResourceRequest", "(Lcom/mapbox/maps/ResourceRequestCallback;Lkotlin/jvm/functions/Function0;)Lcom/mapbox/common/Cancelable;", "", "eventName", "Lcom/mapbox/maps/GenericEventCallback;", "genericEventCallback", "subscribeGenericEvent", "(Ljava/lang/String;Lcom/mapbox/maps/GenericEventCallback;Lkotlin/jvm/functions/Function0;)Lcom/mapbox/common/Cancelable;", "resubscribeStyleLoadListeners", "()V", "onDestroy", "Lcom/mapbox/maps/MapLoadingError;", "error", "sendMapLoadingError", "(Lcom/mapbox/maps/MapLoadingError;)V", "listener", "", "Lcom/mapbox/maps/NativeObserver$ExtendedCancelable;", "cancelableSet", "unsubscribeListener", "(Ljava/lang/Object;Ljava/util/Set;)V", "Lcom/mapbox/maps/NativeMapImpl;", "Ljava/util/concurrent/CopyOnWriteArraySet;", "mapLoadingErrorCallbackSet", "Ljava/util/concurrent/CopyOnWriteArraySet;", "", "_cancelableSet", "Ljava/util/Set;", "get_cancelableSet$maps_sdk_release", "()Ljava/util/Set;", "get_cancelableSet$maps_sdk_release$annotations", "Lcom/mapbox/maps/NativeObserver$ResubscribeExtendedCancelable;", "resubscribableSet", "_resubscribableSet", "get_resubscribableSet$maps_sdk_release", "get_resubscribableSet$maps_sdk_release$annotations", "ExtendedCancelable", "ResubscribeExtendedCancelable", "maps-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NativeObserver {
    private final Set<? extends Cancelable> _cancelableSet;
    private final Set<? extends Cancelable> _resubscribableSet;
    private final CopyOnWriteArraySet<ExtendedCancelable> cancelableSet;
    private final CopyOnWriteArraySet<MapLoadingErrorCallback> mapLoadingErrorCallbackSet;
    private final NativeMapImpl observable;
    private final CopyOnWriteArraySet<ResubscribeExtendedCancelable> resubscribableSet;

    public NativeObserver(NativeMapImpl nativeMapImpl) {
        nativeMapImpl.getClass();
        this.observable = nativeMapImpl;
        this.mapLoadingErrorCallbackSet = new CopyOnWriteArraySet<>();
        CopyOnWriteArraySet<ExtendedCancelable> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        this.cancelableSet = copyOnWriteArraySet;
        this._cancelableSet = copyOnWriteArraySet;
        CopyOnWriteArraySet<ResubscribeExtendedCancelable> copyOnWriteArraySet2 = new CopyOnWriteArraySet<>();
        this.resubscribableSet = copyOnWriteArraySet2;
        this._resubscribableSet = copyOnWriteArraySet2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addOnCameraChangeListener$lambda$2(m4o m4oVar, CameraChanged cameraChanged) {
        m4oVar.getClass();
        cameraChanged.getClass();
        cameraChanged.getTimestamp().getTime();
        cameraChanged.getTimestamp().getTime();
        m4oVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addOnMapIdleListener$lambda$4(p5o p5oVar, MapIdle mapIdle) {
        p5oVar.getClass();
        mapIdle.getClass();
        mapIdle.getTimestamp().getTime();
        mapIdle.getTimestamp().getTime();
        p5oVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addOnMapLoadErrorListener$lambda$5(q5o q5oVar, MapLoadingError mapLoadingError) {
        q5oVar.getClass();
        mapLoadingError.getClass();
        long time = mapLoadingError.getTimestamp().getTime();
        Long lValueOf = Long.valueOf(mapLoadingError.getTimestamp().getTime());
        j5k j5kVarValueOf = j5k.valueOf(mapLoadingError.getType().name());
        String message = mapLoadingError.getMessage();
        message.getClass();
        String sourceId = mapLoadingError.getSourceId();
        CanonicalTileID tileId = mapLoadingError.getTileId();
        new k5k(time, lValueOf, j5kVarValueOf, message, sourceId, tileId != null ? new qsy(tileId.getZ(), tileId.getX(), tileId.getY()) : null);
        q5oVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addOnMapLoadedListener$lambda$3(r5o r5oVar, MapLoaded mapLoaded) {
        r5oVar.getClass();
        mapLoaded.getClass();
        mapLoaded.getTimeInterval().getBegin().getTime();
        mapLoaded.getTimeInterval().getEnd().getTime();
        r5oVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addOnRenderFrameFinishedListener$lambda$14(i6o i6oVar, RenderFrameFinished renderFrameFinished) {
        i6oVar.getClass();
        renderFrameFinished.getClass();
        new p1t(renderFrameFinished.getTimeInterval().getBegin().getTime(), Long.valueOf(renderFrameFinished.getTimeInterval().getEnd().getTime()), r1t.valueOf(renderFrameFinished.getRenderMode().name()), renderFrameFinished.getNeedsRepaint(), renderFrameFinished.getPlacementChanged());
        i6oVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addOnRenderFrameStartedListener$lambda$13(j6o j6oVar, RenderFrameStarted renderFrameStarted) {
        j6oVar.getClass();
        renderFrameStarted.getClass();
        renderFrameStarted.getTimestamp().getTime();
        renderFrameStarted.getTimestamp().getTime();
        j6oVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addOnSourceAddedListener$lambda$9(e7o e7oVar, SourceAdded sourceAdded) {
        e7oVar.getClass();
        sourceAdded.getClass();
        long time = sourceAdded.getTimestamp().getTime();
        Long lValueOf = Long.valueOf(sourceAdded.getTimestamp().getTime());
        String sourceId = sourceAdded.getSourceId();
        sourceId.getClass();
        new vsw(time, lValueOf, sourceId);
        e7oVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addOnSourceDataLoadedListener$lambda$8(f7o f7oVar, SourceDataLoaded sourceDataLoaded) {
        f7oVar.getClass();
        sourceDataLoaded.getClass();
        long time = sourceDataLoaded.getTimeInterval().getBegin().getTime();
        Long lValueOf = Long.valueOf(sourceDataLoaded.getTimeInterval().getEnd().getTime());
        String sourceId = sourceDataLoaded.getSourceId();
        sourceId.getClass();
        xsw xswVarValueOf = xsw.valueOf(sourceDataLoaded.getType().name());
        Boolean loaded = sourceDataLoaded.getLoaded();
        CanonicalTileID tileId = sourceDataLoaded.getTileId();
        new wsw(time, lValueOf, sourceId, xswVarValueOf, loaded, tileId != null ? new qsy(tileId.getZ(), tileId.getX(), tileId.getY()) : null);
        f7oVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addOnSourceRemovedListener$lambda$10(g7o g7oVar, SourceRemoved sourceRemoved) {
        g7oVar.getClass();
        sourceRemoved.getClass();
        long time = sourceRemoved.getTimestamp().getTime();
        Long lValueOf = Long.valueOf(sourceRemoved.getTimestamp().getTime());
        String sourceId = sourceRemoved.getSourceId();
        sourceId.getClass();
        new gtw(time, lValueOf, sourceId);
        g7oVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addOnStyleDataLoadedListener$lambda$7(h7o h7oVar, StyleDataLoaded styleDataLoaded) {
        h7oVar.getClass();
        styleDataLoaded.getClass();
        new pex(styleDataLoaded.getTimeInterval().getBegin().getTime(), Long.valueOf(styleDataLoaded.getTimeInterval().getEnd().getTime()), qex.valueOf(styleDataLoaded.getType().name()));
        h7oVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addOnStyleImageMissingListener$lambda$11(i7o i7oVar, StyleImageMissing styleImageMissing) {
        i7oVar.getClass();
        styleImageMissing.getClass();
        long time = styleImageMissing.getTimestamp().getTime();
        Long lValueOf = Long.valueOf(styleImageMissing.getTimestamp().getTime());
        String imageId = styleImageMissing.getImageId();
        imageId.getClass();
        new zex(time, lValueOf, imageId);
        i7oVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addOnStyleImageUnusedListener$lambda$12(j7o j7oVar, StyleImageRemoveUnused styleImageRemoveUnused) {
        j7oVar.getClass();
        styleImageRemoveUnused.getClass();
        long time = styleImageRemoveUnused.getTimestamp().getTime();
        Long lValueOf = Long.valueOf(styleImageRemoveUnused.getTimestamp().getTime());
        String imageId = styleImageRemoveUnused.getImageId();
        imageId.getClass();
        new afx(time, lValueOf, imageId);
        j7oVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addOnStyleLoadedListener$lambda$6(k7o k7oVar, StyleLoaded styleLoaded) {
        k7oVar.getClass();
        styleLoaded.getClass();
        styleLoaded.getTimeInterval().getBegin().getTime();
        styleLoaded.getTimeInterval().getEnd().getTime();
        k7oVar.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cancelable subscribeCameraChanged$default(NativeObserver nativeObserver, CameraChangedCallback cameraChangedCallback, Function0 function0, m4o m4oVar, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            m4oVar = null;
        }
        return nativeObserver.subscribeCameraChanged(cameraChangedCallback, function0, m4oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cancelable subscribeCameraChangedCoalesced$default(NativeObserver nativeObserver, CameraChangedCoalescedCallback cameraChangedCoalescedCallback, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        return nativeObserver.subscribeCameraChangedCoalesced(cameraChangedCoalescedCallback, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cancelable subscribeGenericEvent$default(NativeObserver nativeObserver, String str, GenericEventCallback genericEventCallback, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        return nativeObserver.subscribeGenericEvent(str, genericEventCallback, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cancelable subscribeMapIdle$default(NativeObserver nativeObserver, MapIdleCallback mapIdleCallback, Function0 function0, p5o p5oVar, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            p5oVar = null;
        }
        return nativeObserver.subscribeMapIdle(mapIdleCallback, function0, p5oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cancelable subscribeMapLoaded$default(NativeObserver nativeObserver, MapLoadedCallback mapLoadedCallback, Function0 function0, r5o r5oVar, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            r5oVar = null;
        }
        return nativeObserver.subscribeMapLoaded(mapLoadedCallback, function0, r5oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cancelable subscribeMapLoadingError$default(NativeObserver nativeObserver, MapLoadingErrorCallback mapLoadingErrorCallback, Function0 function0, q5o q5oVar, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            q5oVar = null;
        }
        return nativeObserver.subscribeMapLoadingError(mapLoadingErrorCallback, function0, q5oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cancelable subscribeRenderFrameFinished$default(NativeObserver nativeObserver, RenderFrameFinishedCallback renderFrameFinishedCallback, Function0 function0, i6o i6oVar, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            i6oVar = null;
        }
        return nativeObserver.subscribeRenderFrameFinished(renderFrameFinishedCallback, function0, i6oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cancelable subscribeRenderFrameStarted$default(NativeObserver nativeObserver, RenderFrameStartedCallback renderFrameStartedCallback, Function0 function0, j6o j6oVar, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            j6oVar = null;
        }
        return nativeObserver.subscribeRenderFrameStarted(renderFrameStartedCallback, function0, j6oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cancelable subscribeResourceRequest$default(NativeObserver nativeObserver, ResourceRequestCallback resourceRequestCallback, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        return nativeObserver.subscribeResourceRequest(resourceRequestCallback, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cancelable subscribeSourceAdded$default(NativeObserver nativeObserver, SourceAddedCallback sourceAddedCallback, Function0 function0, e7o e7oVar, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            e7oVar = null;
        }
        return nativeObserver.subscribeSourceAdded(sourceAddedCallback, function0, e7oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cancelable subscribeSourceDataLoaded$default(NativeObserver nativeObserver, SourceDataLoadedCallback sourceDataLoadedCallback, Function0 function0, f7o f7oVar, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            f7oVar = null;
        }
        return nativeObserver.subscribeSourceDataLoaded(sourceDataLoadedCallback, function0, f7oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cancelable subscribeSourceRemoved$default(NativeObserver nativeObserver, SourceRemovedCallback sourceRemovedCallback, Function0 function0, g7o g7oVar, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            g7oVar = null;
        }
        return nativeObserver.subscribeSourceRemoved(sourceRemovedCallback, function0, g7oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cancelable subscribeStyleDataLoaded$default(NativeObserver nativeObserver, StyleDataLoadedCallback styleDataLoadedCallback, Function0 function0, h7o h7oVar, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            h7oVar = null;
        }
        return nativeObserver.subscribeStyleDataLoaded(styleDataLoadedCallback, function0, h7oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cancelable subscribeStyleImageMissing$default(NativeObserver nativeObserver, StyleImageMissingCallback styleImageMissingCallback, Function0 function0, i7o i7oVar, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            i7oVar = null;
        }
        return nativeObserver.subscribeStyleImageMissing(styleImageMissingCallback, function0, i7oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cancelable subscribeStyleImageRemoveUnused$default(NativeObserver nativeObserver, StyleImageRemoveUnusedCallback styleImageRemoveUnusedCallback, Function0 function0, j7o j7oVar, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            j7oVar = null;
        }
        return nativeObserver.subscribeStyleImageRemoveUnused(styleImageRemoveUnusedCallback, function0, j7oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Cancelable subscribeStyleLoaded$default(NativeObserver nativeObserver, StyleLoadedCallback styleLoadedCallback, Function0 function0, k7o k7oVar, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            k7oVar = null;
        }
        return nativeObserver.subscribeStyleLoaded(styleLoadedCallback, function0, k7oVar);
    }

    private final void unsubscribeListener(Object listener, Set<? extends ExtendedCancelable> cancelableSet) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : cancelableSet) {
            if (Intrinsics.f(((ExtendedCancelable) obj).getListener(), listener)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ExtendedCancelable) it.next()).cancel();
        }
    }

    @v39
    public final void addOnCameraChangeListener(m4o onCameraChangeListener) {
        onCameraChangeListener.getClass();
        subscribeCameraChanged$default(this, new i1f((byte) 28), null, onCameraChangeListener, 2, null);
    }

    @v39
    public final void addOnMapIdleListener(p5o onMapIdleListener) {
        onMapIdleListener.getClass();
        subscribeMapIdle$default(this, new rqk((byte) 25), null, onMapIdleListener, 2, null);
    }

    @v39
    public final void addOnMapLoadErrorListener(q5o onMapLoadErrorListener) {
        onMapLoadErrorListener.getClass();
        subscribeMapLoadingError$default(this, new zll(), null, onMapLoadErrorListener, 2, null);
    }

    @v39
    public final void addOnMapLoadedListener(r5o onMapLoadedListener) {
        onMapLoadedListener.getClass();
        subscribeMapLoaded$default(this, new rqk((byte) 27), null, onMapLoadedListener, 2, null);
    }

    @v39
    public final void addOnRenderFrameFinishedListener(i6o onRenderFrameFinishedListener) {
        onRenderFrameFinishedListener.getClass();
        subscribeRenderFrameFinished$default(this, new rqk((byte) 29), null, onRenderFrameFinishedListener, 2, null);
    }

    @v39
    public final void addOnRenderFrameStartedListener(j6o onRenderFrameStartedListener) {
        onRenderFrameStartedListener.getClass();
        subscribeRenderFrameStarted$default(this, new yll(), null, onRenderFrameStartedListener, 2, null);
    }

    @v39
    public final void addOnSourceAddedListener(e7o onSourceAddedListener) {
        onSourceAddedListener.getClass();
        subscribeSourceAdded$default(this, new yll(), null, onSourceAddedListener, 2, null);
    }

    @v39
    public final void addOnSourceDataLoadedListener(f7o onSourceDataLoadedListener) {
        onSourceDataLoadedListener.getClass();
        subscribeSourceDataLoaded$default(this, new yll(), null, onSourceDataLoadedListener, 2, null);
    }

    @v39
    public final void addOnSourceRemovedListener(g7o onSourceRemovedListener) {
        onSourceRemovedListener.getClass();
        subscribeSourceRemoved$default(this, new yll(), null, onSourceRemovedListener, 2, null);
    }

    @v39
    public final void addOnStyleDataLoadedListener(h7o onStyleDataLoadedListener) {
        onStyleDataLoadedListener.getClass();
        subscribeStyleDataLoaded$default(this, new yll(), null, onStyleDataLoadedListener, 2, null);
    }

    @v39
    public final void addOnStyleImageMissingListener(i7o onStyleImageMissingListener) {
        onStyleImageMissingListener.getClass();
        subscribeStyleImageMissing$default(this, new rqk((byte) 26), null, onStyleImageMissingListener, 2, null);
    }

    @v39
    public final void addOnStyleImageUnusedListener(j7o onStyleImageUnusedListener) {
        onStyleImageUnusedListener.getClass();
        subscribeStyleImageRemoveUnused$default(this, new rqk((byte) 28), null, onStyleImageUnusedListener, 2, null);
    }

    @v39
    public final void addOnStyleLoadedListener(k7o onStyleLoadedListener) {
        onStyleLoadedListener.getClass();
        subscribeStyleLoaded$default(this, new yll(), null, onStyleLoadedListener, 2, null);
    }

    public final Set<? extends Cancelable> get_cancelableSet$maps_sdk_release() {
        return this._cancelableSet;
    }

    public final Set<? extends Cancelable> get_resubscribableSet$maps_sdk_release() {
        return this._resubscribableSet;
    }

    public final void onDestroy() {
        Iterator<T> it = this.cancelableSet.iterator();
        while (it.hasNext()) {
            ((Cancelable) it.next()).cancel();
        }
        Iterator<T> it2 = this.resubscribableSet.iterator();
        while (it2.hasNext()) {
            ((Cancelable) it2.next()).cancel();
        }
    }

    @v39
    public final void removeOnCameraChangeListener(m4o onCameraChangeListener) {
        onCameraChangeListener.getClass();
        unsubscribeListener(onCameraChangeListener, this.cancelableSet);
    }

    @v39
    public final void removeOnMapIdleListener(p5o onMapIdleListener) {
        onMapIdleListener.getClass();
        unsubscribeListener(onMapIdleListener, this.cancelableSet);
    }

    @v39
    public final void removeOnMapLoadErrorListener(q5o onMapLoadErrorListener) {
        onMapLoadErrorListener.getClass();
        unsubscribeListener(onMapLoadErrorListener, this.cancelableSet);
    }

    @v39
    public final void removeOnMapLoadedListener(r5o onMapLoadedListener) {
        onMapLoadedListener.getClass();
        unsubscribeListener(onMapLoadedListener, this.cancelableSet);
    }

    @v39
    public final void removeOnRenderFrameFinishedListener(i6o onRenderFrameFinishedListener) {
        onRenderFrameFinishedListener.getClass();
        unsubscribeListener(onRenderFrameFinishedListener, this.cancelableSet);
    }

    @v39
    public final void removeOnRenderFrameStartedListener(j6o onRenderFrameStartedListener) {
        onRenderFrameStartedListener.getClass();
        unsubscribeListener(onRenderFrameStartedListener, this.cancelableSet);
    }

    @v39
    public final void removeOnSourceAddedListener(e7o onSourceAddedListener) {
        onSourceAddedListener.getClass();
        unsubscribeListener(onSourceAddedListener, this.cancelableSet);
    }

    @v39
    public final void removeOnSourceDataLoadedListener(f7o onSourceDataLoadedListener) {
        onSourceDataLoadedListener.getClass();
        unsubscribeListener(onSourceDataLoadedListener, this.cancelableSet);
    }

    @v39
    public final void removeOnSourceRemovedListener(g7o onSourceRemovedListener) {
        onSourceRemovedListener.getClass();
        unsubscribeListener(onSourceRemovedListener, this.cancelableSet);
    }

    @v39
    public final void removeOnStyleDataLoadedListener(h7o onStyleDataLoadedListener) {
        onStyleDataLoadedListener.getClass();
        unsubscribeListener(onStyleDataLoadedListener, this.resubscribableSet);
    }

    @v39
    public final void removeOnStyleImageMissingListener(i7o onStyleImageMissingListener) {
        onStyleImageMissingListener.getClass();
        unsubscribeListener(onStyleImageMissingListener, this.cancelableSet);
    }

    @v39
    public final void removeOnStyleImageUnusedListener(j7o onStyleImageUnusedListener) {
        onStyleImageUnusedListener.getClass();
        unsubscribeListener(onStyleImageUnusedListener, this.cancelableSet);
    }

    @v39
    public final void removeOnStyleLoadedListener(k7o onStyleLoadedListener) {
        onStyleLoadedListener.getClass();
        unsubscribeListener(onStyleLoadedListener, this.resubscribableSet);
    }

    public final void resubscribeStyleLoadListeners() {
        Iterator<T> it = this.resubscribableSet.iterator();
        while (it.hasNext()) {
            ((ResubscribeExtendedCancelable) it.next()).resubscribe();
        }
    }

    public final void sendMapLoadingError(MapLoadingError error) {
        error.getClass();
        Iterator<T> it = this.mapLoadingErrorCallbackSet.iterator();
        while (it.hasNext()) {
            ((MapLoadingErrorCallback) it.next()).run(error);
        }
    }

    public final Cancelable subscribeCameraChanged(CameraChangedCallback cameraChangedCallback, Function0<Unit> onCancel, m4o onCameraChangeListener) {
        cameraChangedCallback.getClass();
        return new ExtendedCancelable(this, this.observable.subscribe(cameraChangedCallback), onCancel, null, onCameraChangeListener, 4, null);
    }

    public final Cancelable subscribeCameraChangedCoalesced(CameraChangedCoalescedCallback cameraChangedCoalescedCallback, Function0<Unit> onCancel) {
        cameraChangedCoalescedCallback.getClass();
        return new ExtendedCancelable(this, this.observable.subscribe(cameraChangedCoalescedCallback), onCancel, null, null, 12, null);
    }

    public final Cancelable subscribeGenericEvent(String eventName, GenericEventCallback genericEventCallback, Function0<Unit> onCancel) {
        eventName.getClass();
        genericEventCallback.getClass();
        return new ExtendedCancelable(this, this.observable.subscribe(eventName, genericEventCallback), onCancel, null, null, 12, null);
    }

    public final Cancelable subscribeMapIdle(MapIdleCallback mapIdleCallback, Function0<Unit> onCancel, p5o mapIdleListener) {
        mapIdleCallback.getClass();
        return new ExtendedCancelable(this, this.observable.subscribe(mapIdleCallback), onCancel, null, mapIdleListener, 4, null);
    }

    public final Cancelable subscribeMapLoaded(MapLoadedCallback mapLoadedCallback, Function0<Unit> onCancel, r5o mapLoadedListener) {
        mapLoadedCallback.getClass();
        return new ExtendedCancelable(this, this.observable.subscribe(mapLoadedCallback), onCancel, null, mapLoadedListener, 4, null);
    }

    public final Cancelable subscribeMapLoadingError(MapLoadingErrorCallback mapLoadingErrorCallback, Function0<Unit> onCancel, q5o mapLoadingErrorListener) {
        mapLoadingErrorCallback.getClass();
        this.mapLoadingErrorCallbackSet.add(mapLoadingErrorCallback);
        return new ExtendedCancelable(this, this.observable.subscribe(mapLoadingErrorCallback), new AnonymousClass1(mapLoadingErrorCallback, onCancel), null, mapLoadingErrorListener, 4, null);
    }

    public final Cancelable subscribeRenderFrameFinished(RenderFrameFinishedCallback renderFrameFinishedCallback, Function0<Unit> onCancel, i6o renderFrameFinishedListener) {
        renderFrameFinishedCallback.getClass();
        return new ExtendedCancelable(this, this.observable.subscribe(renderFrameFinishedCallback), onCancel, null, renderFrameFinishedListener, 4, null);
    }

    public final Cancelable subscribeRenderFrameStarted(RenderFrameStartedCallback renderFrameStartedCallback, Function0<Unit> onCancel, j6o renderFrameStarted) {
        renderFrameStartedCallback.getClass();
        return new ExtendedCancelable(this, this.observable.subscribe(renderFrameStartedCallback), onCancel, null, renderFrameStarted, 4, null);
    }

    public final Cancelable subscribeResourceRequest(ResourceRequestCallback resourceRequestCallback, Function0<Unit> onCancel) {
        resourceRequestCallback.getClass();
        return new ExtendedCancelable(this, this.observable.subscribe(resourceRequestCallback), onCancel, null, null, 12, null);
    }

    public final Cancelable subscribeSourceAdded(SourceAddedCallback sourceAddedCallback, Function0<Unit> onCancel, e7o sourceAddedListener) {
        sourceAddedCallback.getClass();
        return new ExtendedCancelable(this, this.observable.subscribe(sourceAddedCallback), onCancel, null, sourceAddedListener, 4, null);
    }

    public final Cancelable subscribeSourceDataLoaded(SourceDataLoadedCallback sourceDataLoadedCallback, Function0<Unit> onCancel, f7o sourceDataLoadedListener) {
        sourceDataLoadedCallback.getClass();
        return new ExtendedCancelable(this, this.observable.subscribe(sourceDataLoadedCallback), onCancel, null, sourceDataLoadedListener, 4, null);
    }

    public final Cancelable subscribeSourceRemoved(SourceRemovedCallback sourceRemovedCallback, Function0<Unit> onCancel, g7o sourceRemovedListener) {
        sourceRemovedCallback.getClass();
        return new ExtendedCancelable(this, this.observable.subscribe(sourceRemovedCallback), onCancel, null, sourceRemovedListener, 4, null);
    }

    public final Cancelable subscribeStyleDataLoaded(StyleDataLoadedCallback styleDataLoadedCallback, Function0<Unit> onCancel, h7o styleDataLoadedListener) {
        styleDataLoadedCallback.getClass();
        NativeObserver$subscribeStyleDataLoaded$resubscriber$1 nativeObserver$subscribeStyleDataLoaded$resubscriber$1 = new NativeObserver$subscribeStyleDataLoaded$resubscriber$1(this, styleDataLoadedCallback);
        return new ResubscribeExtendedCancelable(this, nativeObserver$subscribeStyleDataLoaded$resubscriber$1, (Cancelable) nativeObserver$subscribeStyleDataLoaded$resubscriber$1.invoke(), this.resubscribableSet, onCancel, styleDataLoadedListener);
    }

    public final Cancelable subscribeStyleImageMissing(StyleImageMissingCallback styleImageMissingCallback, Function0<Unit> onCancel, i7o styleImageMissingListener) {
        styleImageMissingCallback.getClass();
        return new ExtendedCancelable(this, this.observable.subscribe(styleImageMissingCallback), onCancel, null, styleImageMissingListener, 4, null);
    }

    public final Cancelable subscribeStyleImageRemoveUnused(StyleImageRemoveUnusedCallback styleImageRemoveUnusedCallback, Function0<Unit> onCancel, j7o styleImageUnusedListener) {
        styleImageRemoveUnusedCallback.getClass();
        return new ExtendedCancelable(this, this.observable.subscribe(styleImageRemoveUnusedCallback), onCancel, null, styleImageUnusedListener, 4, null);
    }

    public final Cancelable subscribeStyleLoaded(StyleLoadedCallback styleLoadedCallback, Function0<Unit> onCancel, k7o styleLoadedListener) {
        styleLoadedCallback.getClass();
        NativeObserver$subscribeStyleLoaded$resubscriber$1 nativeObserver$subscribeStyleLoaded$resubscriber$1 = new NativeObserver$subscribeStyleLoaded$resubscriber$1(this, styleLoadedCallback);
        return new ResubscribeExtendedCancelable(this, nativeObserver$subscribeStyleLoaded$resubscriber$1, (Cancelable) nativeObserver$subscribeStyleLoaded$resubscriber$1.invoke(), this.resubscribableSet, onCancel, styleLoadedListener);
    }

    /* JADX INFO: renamed from: com.mapbox.maps.NativeObserver$subscribeMapLoadingError$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class AnonymousClass1 extends unh implements Function0<Unit> {
        final /* synthetic */ MapLoadingErrorCallback $mapLoadingErrorCallback;
        final /* synthetic */ Function0<Unit> $onCancel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MapLoadingErrorCallback mapLoadingErrorCallback, Function0<Unit> function0) {
            super(0);
            this.$mapLoadingErrorCallback = mapLoadingErrorCallback;
            this.$onCancel = function0;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m348invoke() {
            NativeObserver.this.mapLoadingErrorCallbackSet.remove(this.$mapLoadingErrorCallback);
            Function0<Unit> function0 = this.$onCancel;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m348invoke();
            return Unit.a;
        }
    }

    public static /* synthetic */ void get_cancelableSet$maps_sdk_release$annotations() {
    }

    public static /* synthetic */ void get_resubscribableSet$maps_sdk_release$annotations() {
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0092\u0004\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0012\b\u0002\u0010\u0006\u001a\f\u0012\b\u0012\u00060\u0000R\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u0012\u001a\u00020\u0005H\u0016J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u0018\u0010\u0006\u001a\f\u0012\b\u0012\u00060\u0000R\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0002\u001a\u00020\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/mapbox/maps/NativeObserver$ExtendedCancelable;", "Lcom/mapbox/common/Cancelable;", "originalCancelable", "onCancel", "Lkotlin/Function0;", "", "cancelableSet", "", "Lcom/mapbox/maps/NativeObserver;", "listener", "", "(Lcom/mapbox/maps/NativeObserver;Lcom/mapbox/common/Cancelable;Lkotlin/jvm/functions/Function0;Ljava/util/Set;Ljava/lang/Object;)V", "getListener", "()Ljava/lang/Object;", "getOnCancel", "()Lkotlin/jvm/functions/Function0;", "getOriginalCancelable", "()Lcom/mapbox/common/Cancelable;", "cancel", "equals", "", "other", "hashCode", "", "maps-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public class ExtendedCancelable implements Cancelable {
        private final Set<ExtendedCancelable> cancelableSet;
        private final Object listener;
        private final Function0<Unit> onCancel;
        private final Cancelable originalCancelable;
        final /* synthetic */ NativeObserver this$0;

        public ExtendedCancelable(NativeObserver nativeObserver, Cancelable cancelable, Function0<Unit> function0, Set<ExtendedCancelable> set, Object obj) {
            cancelable.getClass();
            set.getClass();
            this.this$0 = nativeObserver;
            this.originalCancelable = cancelable;
            this.onCancel = function0;
            this.cancelableSet = set;
            this.listener = obj;
            set.add(this);
        }

        @Override // com.mapbox.common.Cancelable
        public void cancel() {
            this.cancelableSet.remove(this);
            getOriginalCancelable().cancel();
            Function0<Unit> function0 = this.onCancel;
            if (function0 != null) {
                function0.invoke();
            }
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!getClass().equals(other != null ? other.getClass() : null)) {
                return false;
            }
            other.getClass();
            ExtendedCancelable extendedCancelable = (ExtendedCancelable) other;
            return Intrinsics.f(getOriginalCancelable(), extendedCancelable.getOriginalCancelable()) && Intrinsics.f(this.cancelableSet, extendedCancelable.cancelableSet) && Intrinsics.f(this.onCancel, extendedCancelable.onCancel) && Intrinsics.f(this.listener, extendedCancelable.listener);
        }

        public final Object getListener() {
            return this.listener;
        }

        public final Function0<Unit> getOnCancel() {
            return this.onCancel;
        }

        public Cancelable getOriginalCancelable() {
            return this.originalCancelable;
        }

        public int hashCode() {
            return Objects.hash(getOriginalCancelable(), this.cancelableSet, this.onCancel, this.listener);
        }

        public /* synthetic */ ExtendedCancelable(NativeObserver nativeObserver, Cancelable cancelable, Function0 function0, Set set, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(nativeObserver, cancelable, (i & 2) != 0 ? null : function0, (i & 4) != 0 ? nativeObserver.cancelableSet : set, (i & 8) != 0 ? null : obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002BK\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0006\u0010\u0017\u001a\u00020\nR\u001a\u0010\u0006\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mapbox/maps/NativeObserver$ResubscribeExtendedCancelable;", "Lcom/mapbox/maps/NativeObserver$ExtendedCancelable;", "Lcom/mapbox/maps/NativeObserver;", "resubscriber", "Lkotlin/Function0;", "Lcom/mapbox/common/Cancelable;", "originalCancelable", "cancelableSet", "", "onCancel", "", "listener", "", "(Lcom/mapbox/maps/NativeObserver;Lkotlin/jvm/functions/Function0;Lcom/mapbox/common/Cancelable;Ljava/util/Set;Lkotlin/jvm/functions/Function0;Ljava/lang/Object;)V", "getOriginalCancelable", "()Lcom/mapbox/common/Cancelable;", "setOriginalCancelable", "(Lcom/mapbox/common/Cancelable;)V", "equals", "", "other", "hashCode", "", "resubscribe", "maps-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class ResubscribeExtendedCancelable extends ExtendedCancelable {
        private Cancelable originalCancelable;
        private final Function0<Cancelable> resubscriber;
        final /* synthetic */ NativeObserver this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ResubscribeExtendedCancelable(NativeObserver nativeObserver, Function0<? extends Cancelable> function0, Cancelable cancelable, Set<ResubscribeExtendedCancelable> set, Function0<Unit> function1, Object obj) {
            super(nativeObserver, cancelable, function1, p310.d(set), obj);
            function0.getClass();
            cancelable.getClass();
            set.getClass();
            this.this$0 = nativeObserver;
            this.resubscriber = function0;
            this.originalCancelable = cancelable;
        }

        @Override // com.mapbox.maps.NativeObserver.ExtendedCancelable
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ResubscribeExtendedCancelable.class.equals(other != null ? other.getClass() : null) || !super.equals(other)) {
                return false;
            }
            other.getClass();
            return Intrinsics.f(this.resubscriber, ((ResubscribeExtendedCancelable) other).resubscriber);
        }

        @Override // com.mapbox.maps.NativeObserver.ExtendedCancelable
        public Cancelable getOriginalCancelable() {
            return this.originalCancelable;
        }

        @Override // com.mapbox.maps.NativeObserver.ExtendedCancelable
        public int hashCode() {
            return Objects.hash(Integer.valueOf(super.hashCode()), this.resubscriber);
        }

        public final void resubscribe() {
            getOriginalCancelable().cancel();
            setOriginalCancelable((Cancelable) this.resubscriber.invoke());
        }

        public void setOriginalCancelable(Cancelable cancelable) {
            cancelable.getClass();
            this.originalCancelable = cancelable;
        }

        public /* synthetic */ ResubscribeExtendedCancelable(NativeObserver nativeObserver, Function0 function0, Cancelable cancelable, Set set, Function0 function1, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(nativeObserver, function0, cancelable, set, (i & 8) != 0 ? null : function1, (i & 16) != 0 ? null : obj);
        }
    }
}
