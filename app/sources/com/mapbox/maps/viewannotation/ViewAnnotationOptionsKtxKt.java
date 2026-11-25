package com.mapbox.maps.viewannotation;

import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.geojson.Geometry;
import com.mapbox.maps.AnnotatedFeature;
import com.mapbox.maps.AnnotatedLayerFeature;
import com.mapbox.maps.ViewAnnotationAnchorConfig;
import com.mapbox.maps.ViewAnnotationOptions;
import defpackage.iz4;
import defpackage.unh;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a,\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aG\u0010\u000b\u001a\u00020\u0001*\u00020\u000124\u0010\n\u001a\u001b\u0012\u0017\b\u0001\u0012\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u00030\b\"\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a0\u0010\r\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a:\u0010\u0012\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000f2\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0015\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0017"}, d2 = {"Lkotlin/Function1;", "Lcom/mapbox/maps/ViewAnnotationOptions$Builder;", "", "Lr5c;", "block", "Lcom/mapbox/maps/ViewAnnotationOptions;", "viewAnnotationOptions", "(Lkotlin/jvm/functions/Function1;)Lcom/mapbox/maps/ViewAnnotationOptions;", "", "Lcom/mapbox/maps/ViewAnnotationAnchorConfig$Builder;", "blocks", "annotationAnchors", "(Lcom/mapbox/maps/ViewAnnotationOptions$Builder;[Lkotlin/jvm/functions/Function1;)Lcom/mapbox/maps/ViewAnnotationOptions$Builder;", "annotationAnchor", "(Lcom/mapbox/maps/ViewAnnotationOptions$Builder;Lkotlin/jvm/functions/Function1;)Lcom/mapbox/maps/ViewAnnotationOptions$Builder;", "", "layerId", "Lcom/mapbox/maps/AnnotatedLayerFeature$Builder;", "annotatedLayerFeature", "(Lcom/mapbox/maps/ViewAnnotationOptions$Builder;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/mapbox/maps/ViewAnnotationOptions$Builder;", "Lcom/mapbox/geojson/Geometry;", "geometry", "(Lcom/mapbox/maps/ViewAnnotationOptions$Builder;Lcom/mapbox/geojson/Geometry;)Lcom/mapbox/maps/ViewAnnotationOptions$Builder;", "maps-sdk_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ViewAnnotationOptionsKtxKt {
    public static final ViewAnnotationOptions.Builder annotatedLayerFeature(ViewAnnotationOptions.Builder builder, String str, Function1<? super AnnotatedLayerFeature.Builder, Unit> function1) {
        builder.getClass();
        str.getClass();
        function1.getClass();
        AnnotatedLayerFeature.Builder builderLayerId = new AnnotatedLayerFeature.Builder().layerId(str);
        function1.invoke(builderLayerId);
        ViewAnnotationOptions.Builder builderAnnotatedFeature = builder.annotatedFeature(AnnotatedFeature.valueOf(builderLayerId.build()));
        builderAnnotatedFeature.getClass();
        return builderAnnotatedFeature;
    }

    public static /* synthetic */ ViewAnnotationOptions.Builder annotatedLayerFeature$default(ViewAnnotationOptions.Builder builder, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = AnonymousClass1.INSTANCE;
        }
        builder.getClass();
        str.getClass();
        function1.getClass();
        AnnotatedLayerFeature.Builder builderLayerId = new AnnotatedLayerFeature.Builder().layerId(str);
        function1.invoke(builderLayerId);
        ViewAnnotationOptions.Builder builderAnnotatedFeature = builder.annotatedFeature(AnnotatedFeature.valueOf(builderLayerId.build()));
        builderAnnotatedFeature.getClass();
        return builderAnnotatedFeature;
    }

    public static final ViewAnnotationOptions.Builder annotationAnchor(ViewAnnotationOptions.Builder builder, Function1<? super ViewAnnotationAnchorConfig.Builder, Unit> function1) {
        builder.getClass();
        function1.getClass();
        ViewAnnotationAnchorConfig.Builder builder2 = new ViewAnnotationAnchorConfig.Builder();
        function1.invoke(builder2);
        ViewAnnotationOptions.Builder builderVariableAnchors = builder.variableAnchors(kotlin.collections.a.c(builder2.build()));
        builderVariableAnchors.getClass();
        return builderVariableAnchors;
    }

    public static final ViewAnnotationOptions.Builder annotationAnchors(ViewAnnotationOptions.Builder builder, Function1<? super ViewAnnotationAnchorConfig.Builder, Unit>... function1Arr) {
        builder.getClass();
        function1Arr.getClass();
        ArrayList arrayList = new ArrayList(function1Arr.length);
        for (Function1<? super ViewAnnotationAnchorConfig.Builder, Unit> function1 : function1Arr) {
            ViewAnnotationAnchorConfig.Builder builder2 = new ViewAnnotationAnchorConfig.Builder();
            function1.invoke(builder2);
            arrayList.add(builder2.build());
        }
        Object[] array = arrayList.toArray(new ViewAnnotationAnchorConfig[0]);
        array.getClass();
        ViewAnnotationAnchorConfig[] viewAnnotationAnchorConfigArr = (ViewAnnotationAnchorConfig[]) array;
        ViewAnnotationOptions.Builder builderVariableAnchors = builder.variableAnchors(iz4.j(Arrays.copyOf(viewAnnotationAnchorConfigArr, viewAnnotationAnchorConfigArr.length)));
        builderVariableAnchors.getClass();
        return builderVariableAnchors;
    }

    public static final ViewAnnotationOptions.Builder geometry(ViewAnnotationOptions.Builder builder, Geometry geometry) {
        builder.getClass();
        geometry.getClass();
        ViewAnnotationOptions.Builder builderAnnotatedFeature = builder.annotatedFeature(AnnotatedFeature.valueOf(geometry));
        builderAnnotatedFeature.getClass();
        return builderAnnotatedFeature;
    }

    public static final ViewAnnotationOptions viewAnnotationOptions(Function1<? super ViewAnnotationOptions.Builder, Unit> function1) {
        function1.getClass();
        ViewAnnotationOptions.Builder builder = new ViewAnnotationOptions.Builder();
        function1.invoke(builder);
        ViewAnnotationOptions viewAnnotationOptionsBuild = builder.build();
        viewAnnotationOptionsBuild.getClass();
        return viewAnnotationOptionsBuild;
    }

    /* JADX INFO: renamed from: com.mapbox.maps.viewannotation.ViewAnnotationOptionsKtxKt$annotatedLayerFeature$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/mapbox/maps/AnnotatedLayerFeature$Builder;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = SyslogConstants.LOG_LOCAL6)
    public static final class AnonymousClass1 extends unh implements Function1<AnnotatedLayerFeature.Builder, Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AnnotatedLayerFeature.Builder) obj);
            return Unit.a;
        }

        public final void invoke(AnnotatedLayerFeature.Builder builder) {
            builder.getClass();
        }
    }
}
