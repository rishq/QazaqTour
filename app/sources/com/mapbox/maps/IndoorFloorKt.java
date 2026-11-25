package com.mapbox.maps;

import defpackage.unh;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a:\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0019\b\u0002\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "id", "name", "Lkotlin/Function1;", "Lcom/mapbox/maps/IndoorFloor$Builder;", "", "Lr5c;", "initializer", "Lcom/mapbox/maps/IndoorFloor;", "indoorFloor", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/mapbox/maps/IndoorFloor;", "sdk_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class IndoorFloorKt {
    public static final /* synthetic */ IndoorFloor indoorFloor(String str, String str2, Function1 function1) {
        str.getClass();
        str2.getClass();
        function1.getClass();
        IndoorFloor.Builder builder = new IndoorFloor.Builder(str, str2);
        function1.invoke(builder);
        return builder.build();
    }

    public static /* synthetic */ IndoorFloor indoorFloor$default(String str, String str2, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = AnonymousClass1.INSTANCE;
        }
        return indoorFloor(str, str2, function1);
    }

    /* JADX INFO: renamed from: com.mapbox.maps.IndoorFloorKt$indoorFloor$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/mapbox/maps/IndoorFloor$Builder;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class AnonymousClass1 extends unh implements Function1<IndoorFloor.Builder, Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((IndoorFloor.Builder) obj);
            return Unit.a;
        }

        public final void invoke(IndoorFloor.Builder builder) {
            builder.getClass();
        }
    }
}
