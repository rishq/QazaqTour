package com.mapbox.maps;

import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.maps.interactions.FeatureState;
import com.mapbox.maps.interactions.FeaturesetFeature;
import defpackage.y3e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u0019*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00020\u0003:\u0001\u0019B\u008d\u0001\b\u0012\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012 \u0010\u0015\u001a\u001c\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0004\b\u0016\u0010\u0017BE\b\u0012\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u000e\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0016\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/mapbox/maps/DragInteraction;", "Lcom/mapbox/maps/interactions/FeaturesetFeature;", "T", "Lcom/mapbox/maps/MapInteraction;", "Lcom/mapbox/maps/FeaturesetDescriptor;", "featureset", "Lcom/mapbox/bindgen/Value;", "filter", "", "radius", "Lkotlin/Function2;", "Lcom/mapbox/maps/InteractionContext;", "", "onDragBegin", "Lkotlin/Function1;", "", "onDrag", "onDragEnd", "Lkotlin/Function3;", "Lcom/mapbox/geojson/Feature;", "Lcom/mapbox/maps/FeaturesetFeatureId;", "featuresetFeatureBuilder", "<init>", "(Lcom/mapbox/maps/FeaturesetDescriptor;Lcom/mapbox/bindgen/Value;Ljava/lang/Double;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ly3e;)V", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Companion", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DragInteraction<T extends FeaturesetFeature<?>> extends MapInteraction {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    private DragInteraction(FeaturesetDescriptor featuresetDescriptor, Value value, Double d, final Function2<? super T, ? super InteractionContext, Boolean> function2, final Function1<? super InteractionContext, Unit> function1, final Function1<? super InteractionContext, Unit> function3, final y3e y3eVar) {
        this.coreInteraction = new Interaction(featuresetDescriptor, value, InteractionType.DRAG, new InteractionHandler() { // from class: com.mapbox.maps.DragInteraction.1
            @Override // com.mapbox.maps.InteractionHandler
            public boolean handleBegin(QueriedFeature feature, InteractionContext context) {
                Feature feature2;
                context.getClass();
                if (((feature == null || (feature2 = feature.getFeature()) == null) ? null : feature2.geometry()) == null) {
                    return false;
                }
                Function2<T, InteractionContext, Boolean> function4 = function2;
                y3e y3eVar2 = y3eVar;
                Feature feature3 = feature.getFeature();
                feature3.getClass();
                FeaturesetFeatureId featuresetFeatureId = feature.getFeaturesetFeatureId();
                Value state = feature.getState();
                state.getClass();
                return ((Boolean) function4.invoke(y3eVar2.invoke(feature3, featuresetFeatureId, state), context)).booleanValue();
            }

            @Override // com.mapbox.maps.InteractionHandler
            public void handleChange(InteractionContext context) {
                context.getClass();
                function1.invoke(context);
            }

            @Override // com.mapbox.maps.InteractionHandler
            public void handleEnd(InteractionContext context) {
                context.getClass();
                function3.invoke(context);
            }
        }, d);
    }

    public static final MapInteraction featureset(String str, String str2, Value value, Double d, Function2<? super FeaturesetFeature<FeatureState>, ? super InteractionContext, Boolean> function2, Function1<? super InteractionContext, Unit> function1, Function1<? super InteractionContext, Unit> function3) {
        return INSTANCE.featureset(str, str2, value, d, function2, function1, function3);
    }

    public static final MapInteraction layer(String str, Value value, Function2<? super FeaturesetFeature<FeatureState>, ? super InteractionContext, Boolean> function2, Function1<? super InteractionContext, Unit> function1, Function1<? super InteractionContext, Unit> function3) {
        return INSTANCE.layer(str, value, function2, function1, function3);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0081\u0001\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u001e\u0010\f\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140\u0013H\u0007¢\u0006\u0002\u0010\u0016JK\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u00132\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140\u0013H\u0087\u0002Jd\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u001e\u0010\f\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140\u0013H\u0007¨\u0006\u001b"}, d2 = {"Lcom/mapbox/maps/DragInteraction$Companion;", "", "()V", "featureset", "Lcom/mapbox/maps/MapInteraction;", "id", "", "importId", "filter", "Lcom/mapbox/bindgen/Value;", "radius", "", "onDragBegin", "Lkotlin/Function2;", "Lcom/mapbox/maps/interactions/FeaturesetFeature;", "Lcom/mapbox/maps/interactions/FeatureState;", "Lcom/mapbox/maps/InteractionContext;", "", "onDrag", "Lkotlin/Function1;", "", "onDragEnd", "(Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/bindgen/Value;Ljava/lang/Double;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/mapbox/maps/MapInteraction;", "invoke", "Lcom/mapbox/maps/DragInteraction;", "", "layer", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ MapInteraction featureset$default(Companion companion, String str, String str2, Value value, Double d, Function2 function2, Function1 function1, Function1 function3, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                value = null;
            }
            if ((i & 8) != 0) {
                d = null;
            }
            return companion.featureset(str, str2, value, d, function2, function1, function3);
        }

        public static /* synthetic */ MapInteraction layer$default(Companion companion, String str, Value value, Function2 function2, Function1 function1, Function1 function3, int i, Object obj) {
            if ((i & 2) != 0) {
                value = null;
            }
            return companion.layer(str, value, function2, function1, function3);
        }

        public final MapInteraction featureset(String id, String importId, Value filter, Double radius, Function2<? super FeaturesetFeature<FeatureState>, ? super InteractionContext, Boolean> onDragBegin, Function1<? super InteractionContext, Unit> onDrag, Function1<? super InteractionContext, Unit> onDragEnd) {
            id.getClass();
            onDragBegin.getClass();
            onDrag.getClass();
            onDragEnd.getClass();
            return new DragInteraction(new FeaturesetDescriptor(id, importId, null), filter, radius, onDragBegin, onDrag, onDragEnd, new DragInteraction$Companion$featureset$1(id, importId), null);
        }

        public final /* synthetic */ DragInteraction invoke(Function1 onDragBegin, Function1 onDrag, Function1 onDragEnd) {
            onDragBegin.getClass();
            onDrag.getClass();
            onDragEnd.getClass();
            return new DragInteraction(onDragBegin, onDrag, onDragEnd, null);
        }

        public final MapInteraction layer(String id, Value filter, Function2<? super FeaturesetFeature<FeatureState>, ? super InteractionContext, Boolean> onDragBegin, Function1<? super InteractionContext, Unit> onDrag, Function1<? super InteractionContext, Unit> onDragEnd) {
            id.getClass();
            onDragBegin.getClass();
            onDrag.getClass();
            onDragEnd.getClass();
            return new DragInteraction(new FeaturesetDescriptor(null, null, id), filter, null, onDragBegin, onDrag, onDragEnd, new DragInteraction$Companion$layer$1(id), null);
        }

        private Companion() {
        }

        public final MapInteraction layer(String str, Function2<? super FeaturesetFeature<FeatureState>, ? super InteractionContext, Boolean> function2, Function1<? super InteractionContext, Unit> function1, Function1<? super InteractionContext, Unit> function3) {
            str.getClass();
            function2.getClass();
            function1.getClass();
            function3.getClass();
            return layer$default(this, str, null, function2, function1, function3, 2, null);
        }

        public final MapInteraction featureset(String str, String str2, Function2<? super FeaturesetFeature<FeatureState>, ? super InteractionContext, Boolean> function2, Function1<? super InteractionContext, Unit> function1, Function1<? super InteractionContext, Unit> function3) {
            str.getClass();
            function2.getClass();
            function1.getClass();
            function3.getClass();
            return featureset$default(this, str, str2, null, null, function2, function1, function3, 12, null);
        }

        public final MapInteraction featureset(String str, Function2<? super FeaturesetFeature<FeatureState>, ? super InteractionContext, Boolean> function2, Function1<? super InteractionContext, Unit> function1, Function1<? super InteractionContext, Unit> function3) {
            str.getClass();
            function2.getClass();
            function1.getClass();
            function3.getClass();
            return featureset$default(this, str, null, null, null, function2, function1, function3, 14, null);
        }

        public final MapInteraction featureset(String str, String str2, Value value, Function2<? super FeaturesetFeature<FeatureState>, ? super InteractionContext, Boolean> function2, Function1<? super InteractionContext, Unit> function1, Function1<? super InteractionContext, Unit> function3) {
            str.getClass();
            function2.getClass();
            function1.getClass();
            function3.getClass();
            return featureset$default(this, str, str2, value, null, function2, function1, function3, 8, null);
        }
    }

    public static final MapInteraction layer(String str, Function2<? super FeaturesetFeature<FeatureState>, ? super InteractionContext, Boolean> function2, Function1<? super InteractionContext, Unit> function1, Function1<? super InteractionContext, Unit> function3) {
        return INSTANCE.layer(str, function2, function1, function3);
    }

    public static final MapInteraction featureset(String str, String str2, Value value, Function2<? super FeaturesetFeature<FeatureState>, ? super InteractionContext, Boolean> function2, Function1<? super InteractionContext, Unit> function1, Function1<? super InteractionContext, Unit> function3) {
        return INSTANCE.featureset(str, str2, value, function2, function1, function3);
    }

    public static final MapInteraction featureset(String str, String str2, Function2<? super FeaturesetFeature<FeatureState>, ? super InteractionContext, Boolean> function2, Function1<? super InteractionContext, Unit> function1, Function1<? super InteractionContext, Unit> function3) {
        return INSTANCE.featureset(str, str2, function2, function1, function3);
    }

    public static final MapInteraction featureset(String str, Function2<? super FeaturesetFeature<FeatureState>, ? super InteractionContext, Boolean> function2, Function1<? super InteractionContext, Unit> function1, Function1<? super InteractionContext, Unit> function3) {
        return INSTANCE.featureset(str, function2, function1, function3);
    }

    public /* synthetic */ DragInteraction(Function1 function1, Function1 function2, Function1 function3, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function2, function3);
    }

    public /* synthetic */ DragInteraction(FeaturesetDescriptor featuresetDescriptor, Value value, Double d, Function2 function2, Function1 function1, Function1 function3, y3e y3eVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(featuresetDescriptor, (i & 2) != 0 ? null : value, (i & 4) != 0 ? null : d, function2, function1, function3, y3eVar);
    }

    public /* synthetic */ DragInteraction(FeaturesetDescriptor featuresetDescriptor, Value value, Double d, Function2 function2, Function1 function1, Function1 function3, y3e y3eVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(featuresetDescriptor, value, d, function2, function1, function3, y3eVar);
    }

    private DragInteraction(final Function1<? super InteractionContext, Boolean> function1, final Function1<? super InteractionContext, Unit> function2, final Function1<? super InteractionContext, Unit> function3) {
        this.coreInteraction = new Interaction(null, null, InteractionType.DRAG, new InteractionHandler() { // from class: com.mapbox.maps.DragInteraction.2
            @Override // com.mapbox.maps.InteractionHandler
            public boolean handleBegin(QueriedFeature feature, InteractionContext context) {
                context.getClass();
                return ((Boolean) function1.invoke(context)).booleanValue();
            }

            @Override // com.mapbox.maps.InteractionHandler
            public void handleChange(InteractionContext context) {
                context.getClass();
                function2.invoke(context);
            }

            @Override // com.mapbox.maps.InteractionHandler
            public void handleEnd(InteractionContext context) {
                context.getClass();
                function3.invoke(context);
            }
        }, null);
    }
}
