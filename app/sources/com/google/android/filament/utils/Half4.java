package com.google.android.filament.utils;

import defpackage.k530;
import defpackage.rr4;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bH\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\nB%\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\fB\u001b\b\u0016\u0012\u0006\u0010\t\u001a\u00020\r\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u000fJ\u0018\u0010T\u001a\u00020\u00032\u0006\u0010U\u001a\u00020VH\u0086\u0002¢\u0006\u0004\bW\u0010XJ\u0019\u0010T\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020V2\u0006\u0010Z\u001a\u00020VH\u0086\u0002J!\u0010T\u001a\u00020\r2\u0006\u0010Y\u001a\u00020V2\u0006\u0010Z\u001a\u00020V2\u0006\u0010[\u001a\u00020VH\u0086\u0002J)\u0010T\u001a\u00020\u00002\u0006\u0010Y\u001a\u00020V2\u0006\u0010Z\u001a\u00020V2\u0006\u0010[\u001a\u00020V2\u0006\u0010\\\u001a\u00020VH\u0086\u0002J\u0018\u0010T\u001a\u00020\u00032\u0006\u0010U\u001a\u00020]H\u0086\u0002¢\u0006\u0004\bW\u0010^J\u0019\u0010T\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020]2\u0006\u0010Z\u001a\u00020]H\u0086\u0002J!\u0010T\u001a\u00020\r2\u0006\u0010Y\u001a\u00020]2\u0006\u0010Z\u001a\u00020]2\u0006\u0010[\u001a\u00020]H\u0086\u0002J)\u0010T\u001a\u00020\u00002\u0006\u0010Y\u001a\u00020]2\u0006\u0010Z\u001a\u00020]2\u0006\u0010[\u001a\u00020]2\u0006\u0010\\\u001a\u00020]H\u0086\u0002J\u0018\u0010_\u001a\u00020\u00032\u0006\u0010U\u001a\u00020]H\u0086\n¢\u0006\u0004\b`\u0010^J \u0010a\u001a\u00020b2\u0006\u0010U\u001a\u00020]2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\bc\u0010dJ(\u0010a\u001a\u00020b2\u0006\u0010Y\u001a\u00020]2\u0006\u0010Z\u001a\u00020]2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\be\u0010fJ0\u0010a\u001a\u00020b2\u0006\u0010Y\u001a\u00020]2\u0006\u0010Z\u001a\u00020]2\u0006\u0010[\u001a\u00020]2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\bg\u0010hJ8\u0010a\u001a\u00020b2\u0006\u0010Y\u001a\u00020]2\u0006\u0010Z\u001a\u00020]2\u0006\u0010[\u001a\u00020]2\u0006\u0010\\\u001a\u00020]2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\bi\u0010jJ \u0010a\u001a\u00020b2\u0006\u0010U\u001a\u00020V2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\bc\u0010kJ(\u0010a\u001a\u00020b2\u0006\u0010Y\u001a\u00020V2\u0006\u0010Z\u001a\u00020V2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\be\u0010lJ0\u0010a\u001a\u00020b2\u0006\u0010Y\u001a\u00020V2\u0006\u0010Z\u001a\u00020V2\u0006\u0010[\u001a\u00020V2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\bg\u0010mJ8\u0010a\u001a\u00020b2\u0006\u0010Y\u001a\u00020V2\u0006\u0010Z\u001a\u00020V2\u0006\u0010[\u001a\u00020V2\u0006\u0010\\\u001a\u00020V2\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\bi\u0010nJ\t\u0010o\u001a\u00020\u0000H\u0086\u0002J\t\u0010p\u001a\u00020\u0000H\u0086\u0002J\t\u0010q\u001a\u00020\u0000H\u0086\u0002J\u0018\u0010r\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0086\n¢\u0006\u0004\bs\u0010tJ\u0018\u0010u\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0086\n¢\u0006\u0004\bv\u0010tJ\u0018\u0010w\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0086\n¢\u0006\u0004\bx\u0010tJ\u0018\u0010y\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0086\n¢\u0006\u0004\bz\u0010tJ\u0011\u0010r\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u000bH\u0086\nJ\u0011\u0010u\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u000bH\u0086\nJ\u0011\u0010w\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u000bH\u0086\nJ\u0011\u0010y\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u000bH\u0086\nJ\u0011\u0010r\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\rH\u0086\nJ\u0011\u0010u\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\rH\u0086\nJ\u0011\u0010w\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\rH\u0086\nJ\u0011\u0010y\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\rH\u0086\nJ\u0011\u0010r\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0086\nJ\u0011\u0010u\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0086\nJ\u0011\u0010w\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0086\nJ\u0011\u0010y\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0086\nJ \u0010{\u001a\u00020\u00002\u0012\u0010|\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030}H\u0086\bø\u0001\u0000J\u0006\u0010~\u001a\u00020\u007fJ\u0012\u0010\u0080\u0001\u001a\u00020\u0003HÆ\u0003¢\u0006\u0005\b\u0081\u0001\u0010\u0011J\u0012\u0010\u0082\u0001\u001a\u00020\u0003HÆ\u0003¢\u0006\u0005\b\u0083\u0001\u0010\u0011J\u0012\u0010\u0084\u0001\u001a\u00020\u0003HÆ\u0003¢\u0006\u0005\b\u0085\u0001\u0010\u0011J\u0012\u0010\u0086\u0001\u001a\u00020\u0003HÆ\u0003¢\u0006\u0005\b\u0087\u0001\u0010\u0011J;\u0010\u0088\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0016\u0010\u008b\u0001\u001a\u00030\u008c\u00012\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u008e\u0001\u001a\u00020]HÖ\u0001J\u000b\u0010\u008f\u0001\u001a\u00030\u0090\u0001HÖ\u0001R\u001c\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001c\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0013R\u001c\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0019\u0010\u0011\"\u0004\b\u001a\u0010\u0013R&\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0011\"\u0004\b\u001e\u0010\u0013R&\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R&\u0010\"\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0011\"\u0004\b$\u0010\u0013R&\u0010%\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010\u0013R&\u0010(\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010\u0013R&\u0010+\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010\u0011\"\u0004\b-\u0010\u0013R&\u0010.\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b/\u0010\u0011\"\u0004\b0\u0010\u0013R&\u00101\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00038Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b2\u0010\u0011\"\u0004\b3\u0010\u0013R&\u00104\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b5\u00106\"\u0004\b7\u00108R&\u00109\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b:\u00106\"\u0004\b;\u00108R&\u0010<\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b=\u00106\"\u0004\b>\u00108R&\u0010?\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR&\u0010D\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\bE\u0010A\"\u0004\bF\u0010CR&\u0010G\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\bH\u0010A\"\u0004\bI\u0010CR&\u0010J\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\bK\u0010L\"\u0004\bM\u0010\u000fR&\u0010N\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\bO\u0010L\"\u0004\bP\u0010\u000fR&\u0010Q\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\bR\u0010L\"\u0004\bS\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0091\u0001"}, d2 = {"Lcom/google/android/filament/utils/Half4;", "", "x", "Lcom/google/android/filament/utils/Half;", "y", "z", "w", "<init>", "(SSSSLkotlin/jvm/internal/DefaultConstructorMarker;)V", "v", "(SLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lcom/google/android/filament/utils/Half2;", "(Lcom/google/android/filament/utils/Half2;SSLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lcom/google/android/filament/utils/Half3;", "(Lcom/google/android/filament/utils/Half3;SLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Lcom/google/android/filament/utils/Half4;)V", "getX-SjiOe_E", "()S", "setX-FqSqZzs", "(S)V", "S", "getY-SjiOe_E", "setY-FqSqZzs", "getZ-SjiOe_E", "setZ-FqSqZzs", "getW-SjiOe_E", "setW-FqSqZzs", "value", "r", "getR-SjiOe_E", "setR-FqSqZzs", "g", "getG-SjiOe_E", "setG-FqSqZzs", "b", "getB-SjiOe_E", "setB-FqSqZzs", "a", "getA-SjiOe_E", "setA-FqSqZzs", "s", "getS-SjiOe_E", "setS-FqSqZzs", "t", "getT-SjiOe_E", "setT-FqSqZzs", "p", "getP-SjiOe_E", "setP-FqSqZzs", "q", "getQ-SjiOe_E", "setQ-FqSqZzs", "xy", "getXy", "()Lcom/google/android/filament/utils/Half2;", "setXy", "(Lcom/google/android/filament/utils/Half2;)V", "rg", "getRg", "setRg", "st", "getSt", "setSt", "rgb", "getRgb", "()Lcom/google/android/filament/utils/Half3;", "setRgb", "(Lcom/google/android/filament/utils/Half3;)V", "xyz", "getXyz", "setXyz", "stp", "getStp", "setStp", "rgba", "getRgba", "()Lcom/google/android/filament/utils/Half4;", "setRgba", "xyzw", "getXyzw", "setXyzw", "stpq", "getStpq", "setStpq", "get", "index", "Lcom/google/android/filament/utils/VectorComponent;", "get-YoEgL-c", "(Lcom/google/android/filament/utils/VectorComponent;)S", "index1", "index2", "index3", "index4", "", "(I)S", "invoke", "invoke-YoEgL-c", "set", "", "set-2gewN4s", "(IS)V", "set-Zf4qYnQ", "(IIS)V", "set-lJVBvKs", "(IIIS)V", "set-iseE3Dc", "(IIIIS)V", "(Lcom/google/android/filament/utils/VectorComponent;S)V", "(Lcom/google/android/filament/utils/VectorComponent;Lcom/google/android/filament/utils/VectorComponent;S)V", "(Lcom/google/android/filament/utils/VectorComponent;Lcom/google/android/filament/utils/VectorComponent;Lcom/google/android/filament/utils/VectorComponent;S)V", "(Lcom/google/android/filament/utils/VectorComponent;Lcom/google/android/filament/utils/VectorComponent;Lcom/google/android/filament/utils/VectorComponent;Lcom/google/android/filament/utils/VectorComponent;S)V", "unaryMinus", "inc", "dec", "plus", "plus-FqSqZzs", "(S)Lcom/google/android/filament/utils/Half4;", "minus", "minus-FqSqZzs", "times", "times-FqSqZzs", "div", "div-FqSqZzs", "transform", "block", "Lkotlin/Function1;", "toFloatArray", "", "component1", "component1-SjiOe_E", "component2", "component2-SjiOe_E", "component3", "component3-SjiOe_E", "component4", "component4-SjiOe_E", "copy", "copy-hhbWti4", "(SSSS)Lcom/google/android/filament/utils/Half4;", "equals", "", "other", "hashCode", "toString", "", "filament-utils-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Half4 {
    private short w;
    private short x;
    private short y;
    private short z;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VectorComponent.values().length];
            try {
                iArr[VectorComponent.X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VectorComponent.R.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VectorComponent.S.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VectorComponent.Y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VectorComponent.G.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VectorComponent.T.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VectorComponent.Z.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[VectorComponent.B.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[VectorComponent.P.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[VectorComponent.W.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[VectorComponent.A.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[VectorComponent.Q.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ Half4(short s, short s2, short s3, short s4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Half.INSTANCE.m140getPOSITIVE_ZEROSjiOe_E() : s, (i & 2) != 0 ? Half.INSTANCE.m140getPOSITIVE_ZEROSjiOe_E() : s2, (i & 4) != 0 ? Half.INSTANCE.m140getPOSITIVE_ZEROSjiOe_E() : s3, (i & 8) != 0 ? Half.INSTANCE.m140getPOSITIVE_ZEROSjiOe_E() : s4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: copy-hhbWti4$default, reason: not valid java name */
    public static /* synthetic */ Half4 m204copyhhbWti4$default(Half4 half4, short s, short s2, short s3, short s4, int i, Object obj) {
        if ((i & 1) != 0) {
            s = half4.x;
        }
        if ((i & 2) != 0) {
            s2 = half4.y;
        }
        if ((i & 4) != 0) {
            s3 = half4.z;
        }
        if ((i & 8) != 0) {
            s4 = half4.w;
        }
        return half4.m209copyhhbWti4(s, s2, s3, s4);
    }

    /* JADX INFO: renamed from: component1-SjiOe_E, reason: not valid java name and from getter */
    public final short getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2-SjiOe_E, reason: not valid java name and from getter */
    public final short getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component3-SjiOe_E, reason: not valid java name and from getter */
    public final short getZ() {
        return this.z;
    }

    /* JADX INFO: renamed from: component4-SjiOe_E, reason: not valid java name and from getter */
    public final short getW() {
        return this.w;
    }

    /* JADX INFO: renamed from: copy-hhbWti4, reason: not valid java name */
    public final Half4 m209copyhhbWti4(short x, short y, short z, short w) {
        return new Half4(x, y, z, w, (DefaultConstructorMarker) null);
    }

    public final Half4 dec() {
        short s = this.x;
        this.x = Half.m92decSjiOe_E(s);
        short s2 = this.y;
        this.y = Half.m92decSjiOe_E(s2);
        short s3 = this.z;
        this.z = Half.m92decSjiOe_E(s3);
        short s4 = this.w;
        this.w = Half.m92decSjiOe_E(s4);
        return new Half4(s, s2, s3, s4, (DefaultConstructorMarker) null);
    }

    public final Half4 div(Half4 v) {
        v.getClass();
        return new Half4(Half.m93div5SPjhV8(m222getXSjiOe_E(), v.m222getXSjiOe_E()), Half.m93div5SPjhV8(m223getYSjiOe_E(), v.m223getYSjiOe_E()), Half.m93div5SPjhV8(m224getZSjiOe_E(), v.m224getZSjiOe_E()), Half.m93div5SPjhV8(m221getWSjiOe_E(), v.m221getWSjiOe_E()), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: div-FqSqZzs, reason: not valid java name */
    public final Half4 m210divFqSqZzs(short v) {
        return new Half4(Half.m93div5SPjhV8(m222getXSjiOe_E(), v), Half.m93div5SPjhV8(m223getYSjiOe_E(), v), Half.m93div5SPjhV8(m224getZSjiOe_E(), v), Half.m93div5SPjhV8(m221getWSjiOe_E(), v), (DefaultConstructorMarker) null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Half4)) {
            return false;
        }
        Half4 half4 = (Half4) other;
        return Half.m95equalsimpl0(this.x, half4.x) && Half.m95equalsimpl0(this.y, half4.y) && Half.m95equalsimpl0(this.z, half4.z) && Half.m95equalsimpl0(this.w, half4.w);
    }

    public final Half4 get(VectorComponent index1, VectorComponent index2, VectorComponent index3, VectorComponent index4) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        index4.getClass();
        return new Half4(m212getYoEgLc(index1), m212getYoEgLc(index2), m212getYoEgLc(index3), m212getYoEgLc(index4), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: get-YoEgL-c, reason: not valid java name */
    public final short m212getYoEgLc(VectorComponent index) {
        index.getClass();
        switch (WhenMappings.$EnumSwitchMapping$0[index.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return this.x;
            case 4:
            case 5:
            case 6:
                return this.y;
            case 7:
            case 8:
            case 9:
                return this.z;
            case 10:
            case 11:
            case 12:
                return this.w;
            default:
                k530.a();
                return (short) 0;
        }
    }

    /* JADX INFO: renamed from: getA-SjiOe_E, reason: not valid java name */
    public final short m213getASjiOe_E() {
        return m221getWSjiOe_E();
    }

    /* JADX INFO: renamed from: getB-SjiOe_E, reason: not valid java name */
    public final short m214getBSjiOe_E() {
        return m224getZSjiOe_E();
    }

    /* JADX INFO: renamed from: getG-SjiOe_E, reason: not valid java name */
    public final short m215getGSjiOe_E() {
        return m223getYSjiOe_E();
    }

    /* JADX INFO: renamed from: getP-SjiOe_E, reason: not valid java name */
    public final short m216getPSjiOe_E() {
        return m224getZSjiOe_E();
    }

    /* JADX INFO: renamed from: getQ-SjiOe_E, reason: not valid java name */
    public final short m217getQSjiOe_E() {
        return m221getWSjiOe_E();
    }

    /* JADX INFO: renamed from: getR-SjiOe_E, reason: not valid java name */
    public final short m218getRSjiOe_E() {
        return m222getXSjiOe_E();
    }

    public final Half2 getRg() {
        return new Half2(m222getXSjiOe_E(), m223getYSjiOe_E(), null);
    }

    public final Half3 getRgb() {
        return new Half3(m222getXSjiOe_E(), m223getYSjiOe_E(), m224getZSjiOe_E(), (DefaultConstructorMarker) null);
    }

    public final Half4 getRgba() {
        return new Half4(m222getXSjiOe_E(), m223getYSjiOe_E(), m224getZSjiOe_E(), m221getWSjiOe_E(), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: getS-SjiOe_E, reason: not valid java name */
    public final short m219getSSjiOe_E() {
        return m222getXSjiOe_E();
    }

    public final Half2 getSt() {
        return new Half2(m222getXSjiOe_E(), m223getYSjiOe_E(), null);
    }

    public final Half3 getStp() {
        return new Half3(m222getXSjiOe_E(), m223getYSjiOe_E(), m224getZSjiOe_E(), (DefaultConstructorMarker) null);
    }

    public final Half4 getStpq() {
        return new Half4(m222getXSjiOe_E(), m223getYSjiOe_E(), m224getZSjiOe_E(), m221getWSjiOe_E(), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: getT-SjiOe_E, reason: not valid java name */
    public final short m220getTSjiOe_E() {
        return m223getYSjiOe_E();
    }

    /* JADX INFO: renamed from: getW-SjiOe_E, reason: not valid java name */
    public final short m221getWSjiOe_E() {
        return this.w;
    }

    /* JADX INFO: renamed from: getX-SjiOe_E, reason: not valid java name */
    public final short m222getXSjiOe_E() {
        return this.x;
    }

    public final Half2 getXy() {
        return new Half2(m222getXSjiOe_E(), m223getYSjiOe_E(), null);
    }

    public final Half3 getXyz() {
        return new Half3(m222getXSjiOe_E(), m223getYSjiOe_E(), m224getZSjiOe_E(), (DefaultConstructorMarker) null);
    }

    public final Half4 getXyzw() {
        return new Half4(m222getXSjiOe_E(), m223getYSjiOe_E(), m224getZSjiOe_E(), m221getWSjiOe_E(), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: getY-SjiOe_E, reason: not valid java name */
    public final short m223getYSjiOe_E() {
        return this.y;
    }

    /* JADX INFO: renamed from: getZ-SjiOe_E, reason: not valid java name */
    public final short m224getZSjiOe_E() {
        return this.z;
    }

    public int hashCode() {
        return Half.m101hashCodeimpl(this.w) + ((Half.m101hashCodeimpl(this.z) + ((Half.m101hashCodeimpl(this.y) + (Half.m101hashCodeimpl(this.x) * 31)) * 31)) * 31);
    }

    public final Half4 inc() {
        short s = this.x;
        this.x = Half.m102incSjiOe_E(s);
        short s2 = this.y;
        this.y = Half.m102incSjiOe_E(s2);
        short s3 = this.z;
        this.z = Half.m102incSjiOe_E(s3);
        short s4 = this.w;
        this.w = Half.m102incSjiOe_E(s4);
        return new Half4(s, s2, s3, s4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: invoke-YoEgL-c, reason: not valid java name */
    public final short m225invokeYoEgLc(int index) {
        return m211getYoEgLc(index - 1);
    }

    public final Half4 minus(Half4 v) {
        v.getClass();
        return new Half4(Half.m108minus5SPjhV8(m222getXSjiOe_E(), v.m222getXSjiOe_E()), Half.m108minus5SPjhV8(m223getYSjiOe_E(), v.m223getYSjiOe_E()), Half.m108minus5SPjhV8(m224getZSjiOe_E(), v.m224getZSjiOe_E()), Half.m108minus5SPjhV8(m221getWSjiOe_E(), v.m221getWSjiOe_E()), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: minus-FqSqZzs, reason: not valid java name */
    public final Half4 m226minusFqSqZzs(short v) {
        return new Half4(Half.m108minus5SPjhV8(m222getXSjiOe_E(), v), Half.m108minus5SPjhV8(m223getYSjiOe_E(), v), Half.m108minus5SPjhV8(m224getZSjiOe_E(), v), Half.m108minus5SPjhV8(m221getWSjiOe_E(), v), (DefaultConstructorMarker) null);
    }

    public final Half4 plus(Half4 v) {
        v.getClass();
        return new Half4(Half.m112plus5SPjhV8(m222getXSjiOe_E(), v.m222getXSjiOe_E()), Half.m112plus5SPjhV8(m223getYSjiOe_E(), v.m223getYSjiOe_E()), Half.m112plus5SPjhV8(m224getZSjiOe_E(), v.m224getZSjiOe_E()), Half.m112plus5SPjhV8(m221getWSjiOe_E(), v.m221getWSjiOe_E()), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: plus-FqSqZzs, reason: not valid java name */
    public final Half4 m227plusFqSqZzs(short v) {
        return new Half4(Half.m112plus5SPjhV8(m222getXSjiOe_E(), v), Half.m112plus5SPjhV8(m223getYSjiOe_E(), v), Half.m112plus5SPjhV8(m224getZSjiOe_E(), v), Half.m112plus5SPjhV8(m221getWSjiOe_E(), v), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: set-2gewN4s, reason: not valid java name */
    public final void m229set2gewN4s(VectorComponent index, short v) {
        index.getClass();
        switch (WhenMappings.$EnumSwitchMapping$0[index.ordinal()]) {
            case 1:
            case 2:
            case 3:
                this.x = v;
                break;
            case 4:
            case 5:
            case 6:
                this.y = v;
                break;
            case 7:
            case 8:
            case 9:
                this.z = v;
                break;
            case 10:
            case 11:
            case 12:
                this.w = v;
                break;
            default:
                k530.a();
                break;
        }
    }

    /* JADX INFO: renamed from: set-Zf4qYnQ, reason: not valid java name */
    public final void m231setZf4qYnQ(VectorComponent index1, VectorComponent index2, short v) {
        index1.getClass();
        index2.getClass();
        m229set2gewN4s(index1, v);
        m229set2gewN4s(index2, v);
    }

    /* JADX INFO: renamed from: set-iseE3Dc, reason: not valid java name */
    public final void m233setiseE3Dc(VectorComponent index1, VectorComponent index2, VectorComponent index3, VectorComponent index4, short v) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        index4.getClass();
        m229set2gewN4s(index1, v);
        m229set2gewN4s(index2, v);
        m229set2gewN4s(index3, v);
        m229set2gewN4s(index4, v);
    }

    /* JADX INFO: renamed from: set-lJVBvKs, reason: not valid java name */
    public final void m235setlJVBvKs(VectorComponent index1, VectorComponent index2, VectorComponent index3, short v) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        m229set2gewN4s(index1, v);
        m229set2gewN4s(index2, v);
        m229set2gewN4s(index3, v);
    }

    /* JADX INFO: renamed from: setA-FqSqZzs, reason: not valid java name */
    public final void m236setAFqSqZzs(short s) {
        m244setWFqSqZzs(s);
    }

    /* JADX INFO: renamed from: setB-FqSqZzs, reason: not valid java name */
    public final void m237setBFqSqZzs(short s) {
        m247setZFqSqZzs(s);
    }

    /* JADX INFO: renamed from: setG-FqSqZzs, reason: not valid java name */
    public final void m238setGFqSqZzs(short s) {
        m246setYFqSqZzs(s);
    }

    /* JADX INFO: renamed from: setP-FqSqZzs, reason: not valid java name */
    public final void m239setPFqSqZzs(short s) {
        m247setZFqSqZzs(s);
    }

    /* JADX INFO: renamed from: setQ-FqSqZzs, reason: not valid java name */
    public final void m240setQFqSqZzs(short s) {
        m244setWFqSqZzs(s);
    }

    /* JADX INFO: renamed from: setR-FqSqZzs, reason: not valid java name */
    public final void m241setRFqSqZzs(short s) {
        m245setXFqSqZzs(s);
    }

    public final void setRg(Half2 half2) {
        half2.getClass();
        m245setXFqSqZzs(half2.m152getXSjiOe_E());
        m246setYFqSqZzs(half2.m153getYSjiOe_E());
    }

    public final void setRgb(Half3 half3) {
        half3.getClass();
        m245setXFqSqZzs(half3.m182getXSjiOe_E());
        m246setYFqSqZzs(half3.m183getYSjiOe_E());
        m247setZFqSqZzs(half3.m184getZSjiOe_E());
    }

    public final void setRgba(Half4 half4) {
        half4.getClass();
        m245setXFqSqZzs(half4.m222getXSjiOe_E());
        m246setYFqSqZzs(half4.m223getYSjiOe_E());
        m247setZFqSqZzs(half4.m224getZSjiOe_E());
        m244setWFqSqZzs(half4.m221getWSjiOe_E());
    }

    /* JADX INFO: renamed from: setS-FqSqZzs, reason: not valid java name */
    public final void m242setSFqSqZzs(short s) {
        m245setXFqSqZzs(s);
    }

    public final void setSt(Half2 half2) {
        half2.getClass();
        m245setXFqSqZzs(half2.m152getXSjiOe_E());
        m246setYFqSqZzs(half2.m153getYSjiOe_E());
    }

    public final void setStp(Half3 half3) {
        half3.getClass();
        m245setXFqSqZzs(half3.m182getXSjiOe_E());
        m246setYFqSqZzs(half3.m183getYSjiOe_E());
        m247setZFqSqZzs(half3.m184getZSjiOe_E());
    }

    public final void setStpq(Half4 half4) {
        half4.getClass();
        m245setXFqSqZzs(half4.m222getXSjiOe_E());
        m246setYFqSqZzs(half4.m223getYSjiOe_E());
        m247setZFqSqZzs(half4.m224getZSjiOe_E());
        m244setWFqSqZzs(half4.m221getWSjiOe_E());
    }

    /* JADX INFO: renamed from: setT-FqSqZzs, reason: not valid java name */
    public final void m243setTFqSqZzs(short s) {
        m246setYFqSqZzs(s);
    }

    /* JADX INFO: renamed from: setW-FqSqZzs, reason: not valid java name */
    public final void m244setWFqSqZzs(short s) {
        this.w = s;
    }

    /* JADX INFO: renamed from: setX-FqSqZzs, reason: not valid java name */
    public final void m245setXFqSqZzs(short s) {
        this.x = s;
    }

    public final void setXy(Half2 half2) {
        half2.getClass();
        m245setXFqSqZzs(half2.m152getXSjiOe_E());
        m246setYFqSqZzs(half2.m153getYSjiOe_E());
    }

    public final void setXyz(Half3 half3) {
        half3.getClass();
        m245setXFqSqZzs(half3.m182getXSjiOe_E());
        m246setYFqSqZzs(half3.m183getYSjiOe_E());
        m247setZFqSqZzs(half3.m184getZSjiOe_E());
    }

    public final void setXyzw(Half4 half4) {
        half4.getClass();
        m245setXFqSqZzs(half4.m222getXSjiOe_E());
        m246setYFqSqZzs(half4.m223getYSjiOe_E());
        m247setZFqSqZzs(half4.m224getZSjiOe_E());
        m244setWFqSqZzs(half4.m221getWSjiOe_E());
    }

    /* JADX INFO: renamed from: setY-FqSqZzs, reason: not valid java name */
    public final void m246setYFqSqZzs(short s) {
        this.y = s;
    }

    /* JADX INFO: renamed from: setZ-FqSqZzs, reason: not valid java name */
    public final void m247setZFqSqZzs(short s) {
        this.z = s;
    }

    public final Half4 times(Half4 v) {
        v.getClass();
        return new Half4(Half.m115times5SPjhV8(m222getXSjiOe_E(), v.m222getXSjiOe_E()), Half.m115times5SPjhV8(m223getYSjiOe_E(), v.m223getYSjiOe_E()), Half.m115times5SPjhV8(m224getZSjiOe_E(), v.m224getZSjiOe_E()), Half.m115times5SPjhV8(m221getWSjiOe_E(), v.m221getWSjiOe_E()), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: times-FqSqZzs, reason: not valid java name */
    public final Half4 m248timesFqSqZzs(short v) {
        return new Half4(Half.m115times5SPjhV8(m222getXSjiOe_E(), v), Half.m115times5SPjhV8(m223getYSjiOe_E(), v), Half.m115times5SPjhV8(m224getZSjiOe_E(), v), Half.m115times5SPjhV8(m221getWSjiOe_E(), v), (DefaultConstructorMarker) null);
    }

    public final float[] toFloatArray() {
        return new float[]{Half.m119toFloatimpl(this.x), Half.m119toFloatimpl(this.y), Half.m119toFloatimpl(this.z), Half.m119toFloatimpl(this.w)};
    }

    public String toString() {
        String strM124toStringimpl = Half.m124toStringimpl(this.x);
        String strM124toStringimpl2 = Half.m124toStringimpl(this.y);
        return rr4.r(rr4.w("Half4(x=", strM124toStringimpl, ", y=", strM124toStringimpl2, ", z="), Half.m124toStringimpl(this.z), ", w=", Half.m124toStringimpl(this.w), ")");
    }

    public final Half4 transform(Function1<? super Half, Half> block) {
        block.getClass();
        m245setXFqSqZzs(((Half) block.invoke(Half.m89boximpl(m222getXSjiOe_E()))).getV());
        m246setYFqSqZzs(((Half) block.invoke(Half.m89boximpl(m223getYSjiOe_E()))).getV());
        m247setZFqSqZzs(((Half) block.invoke(Half.m89boximpl(m224getZSjiOe_E()))).getV());
        m244setWFqSqZzs(((Half) block.invoke(Half.m89boximpl(m221getWSjiOe_E()))).getV());
        return this;
    }

    public final Half4 unaryMinus() {
        return new Half4(Half.m125unaryMinusSjiOe_E(this.x), Half.m125unaryMinusSjiOe_E(this.y), Half.m125unaryMinusSjiOe_E(this.z), Half.m125unaryMinusSjiOe_E(this.w), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: set-Zf4qYnQ, reason: not valid java name */
    public final void m230setZf4qYnQ(int index1, int index2, short v) {
        m228set2gewN4s(index1, v);
        m228set2gewN4s(index2, v);
    }

    /* JADX INFO: renamed from: set-lJVBvKs, reason: not valid java name */
    public final void m234setlJVBvKs(int index1, int index2, int index3, short v) {
        m228set2gewN4s(index1, v);
        m228set2gewN4s(index2, v);
        m228set2gewN4s(index3, v);
    }

    /* JADX INFO: renamed from: set-iseE3Dc, reason: not valid java name */
    public final void m232setiseE3Dc(int index1, int index2, int index3, int index4, short v) {
        m228set2gewN4s(index1, v);
        m228set2gewN4s(index2, v);
        m228set2gewN4s(index3, v);
        m228set2gewN4s(index4, v);
    }

    /* JADX INFO: renamed from: set-2gewN4s, reason: not valid java name */
    public final void m228set2gewN4s(int index, short v) {
        if (index == 0) {
            this.x = v;
            return;
        }
        if (index == 1) {
            this.y = v;
            return;
        }
        if (index == 2) {
            this.z = v;
        } else if (index == 3) {
            this.w = v;
        } else {
            k530.l("index must be in 0..3");
        }
    }

    /* JADX INFO: renamed from: get-YoEgL-c, reason: not valid java name */
    public final short m211getYoEgLc(int index) {
        if (index == 0) {
            return this.x;
        }
        if (index == 1) {
            return this.y;
        }
        if (index == 2) {
            return this.z;
        }
        if (index == 3) {
            return this.w;
        }
        k530.l("index must be in 0..3");
        return (short) 0;
    }

    public final Half3 get(VectorComponent index1, VectorComponent index2, VectorComponent index3) {
        index1.getClass();
        index2.getClass();
        index3.getClass();
        return new Half3(m212getYoEgLc(index1), m212getYoEgLc(index2), m212getYoEgLc(index3), (DefaultConstructorMarker) null);
    }

    public final Half2 get(VectorComponent index1, VectorComponent index2) {
        index1.getClass();
        index2.getClass();
        return new Half2(m212getYoEgLc(index1), m212getYoEgLc(index2), null);
    }

    public final Half2 get(int index1, int index2) {
        return new Half2(m211getYoEgLc(index1), m211getYoEgLc(index2), null);
    }

    public final Half3 get(int index1, int index2, int index3) {
        return new Half3(m211getYoEgLc(index1), m211getYoEgLc(index2), m211getYoEgLc(index3), (DefaultConstructorMarker) null);
    }

    public final Half4 get(int index1, int index2, int index3, int index4) {
        return new Half4(m211getYoEgLc(index1), m211getYoEgLc(index2), m211getYoEgLc(index3), m211getYoEgLc(index4), (DefaultConstructorMarker) null);
    }

    public /* synthetic */ Half4(Half3 half3, short s, DefaultConstructorMarker defaultConstructorMarker) {
        this(half3, s);
    }

    public /* synthetic */ Half4(short s, DefaultConstructorMarker defaultConstructorMarker) {
        this(s);
    }

    public /* synthetic */ Half4(short s, short s2, short s3, short s4, DefaultConstructorMarker defaultConstructorMarker) {
        this(s, s2, s3, s4);
    }

    private Half4(short s, short s2, short s3, short s4) {
        this.x = s;
        this.y = s2;
        this.z = s3;
        this.w = s4;
    }

    public /* synthetic */ Half4(Half2 half2, short s, short s2, DefaultConstructorMarker defaultConstructorMarker) {
        this(half2, s, s2);
    }

    public final Half4 div(Half3 v) {
        v.getClass();
        return new Half4(Half.m93div5SPjhV8(m222getXSjiOe_E(), v.m182getXSjiOe_E()), Half.m93div5SPjhV8(m223getYSjiOe_E(), v.m183getYSjiOe_E()), Half.m93div5SPjhV8(m224getZSjiOe_E(), v.m184getZSjiOe_E()), m221getWSjiOe_E(), (DefaultConstructorMarker) null);
    }

    public final Half4 minus(Half3 v) {
        v.getClass();
        return new Half4(Half.m108minus5SPjhV8(m222getXSjiOe_E(), v.m182getXSjiOe_E()), Half.m108minus5SPjhV8(m223getYSjiOe_E(), v.m183getYSjiOe_E()), Half.m108minus5SPjhV8(m224getZSjiOe_E(), v.m184getZSjiOe_E()), m221getWSjiOe_E(), (DefaultConstructorMarker) null);
    }

    public final Half4 plus(Half3 v) {
        v.getClass();
        return new Half4(Half.m112plus5SPjhV8(m222getXSjiOe_E(), v.m182getXSjiOe_E()), Half.m112plus5SPjhV8(m223getYSjiOe_E(), v.m183getYSjiOe_E()), Half.m112plus5SPjhV8(m224getZSjiOe_E(), v.m184getZSjiOe_E()), m221getWSjiOe_E(), (DefaultConstructorMarker) null);
    }

    public final Half4 times(Half3 v) {
        v.getClass();
        return new Half4(Half.m115times5SPjhV8(m222getXSjiOe_E(), v.m182getXSjiOe_E()), Half.m115times5SPjhV8(m223getYSjiOe_E(), v.m183getYSjiOe_E()), Half.m115times5SPjhV8(m224getZSjiOe_E(), v.m184getZSjiOe_E()), m221getWSjiOe_E(), (DefaultConstructorMarker) null);
    }

    private Half4(short s) {
        this(s, s, s, s, (DefaultConstructorMarker) null);
    }

    public final Half4 div(Half2 v) {
        v.getClass();
        return new Half4(Half.m93div5SPjhV8(m222getXSjiOe_E(), v.m152getXSjiOe_E()), Half.m93div5SPjhV8(m223getYSjiOe_E(), v.m153getYSjiOe_E()), m224getZSjiOe_E(), m221getWSjiOe_E(), (DefaultConstructorMarker) null);
    }

    public final Half4 minus(Half2 v) {
        v.getClass();
        return new Half4(Half.m108minus5SPjhV8(m222getXSjiOe_E(), v.m152getXSjiOe_E()), Half.m108minus5SPjhV8(m223getYSjiOe_E(), v.m153getYSjiOe_E()), m224getZSjiOe_E(), m221getWSjiOe_E(), (DefaultConstructorMarker) null);
    }

    public final Half4 plus(Half2 v) {
        v.getClass();
        return new Half4(Half.m112plus5SPjhV8(m222getXSjiOe_E(), v.m152getXSjiOe_E()), Half.m112plus5SPjhV8(m223getYSjiOe_E(), v.m153getYSjiOe_E()), m224getZSjiOe_E(), m221getWSjiOe_E(), (DefaultConstructorMarker) null);
    }

    public final Half4 times(Half2 v) {
        v.getClass();
        return new Half4(Half.m115times5SPjhV8(m222getXSjiOe_E(), v.m152getXSjiOe_E()), Half.m115times5SPjhV8(m223getYSjiOe_E(), v.m153getYSjiOe_E()), m224getZSjiOe_E(), m221getWSjiOe_E(), (DefaultConstructorMarker) null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private Half4(Half2 half2, short s, short s2) {
        this(half2.m152getXSjiOe_E(), half2.m153getYSjiOe_E(), s, s2, (DefaultConstructorMarker) null);
        half2.getClass();
    }

    public /* synthetic */ Half4(Half2 half2, short s, short s2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(half2, (i & 2) != 0 ? Half.INSTANCE.m140getPOSITIVE_ZEROSjiOe_E() : s, (i & 4) != 0 ? Half.INSTANCE.m140getPOSITIVE_ZEROSjiOe_E() : s2, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private Half4(Half3 half3, short s) {
        this(half3.m182getXSjiOe_E(), half3.m183getYSjiOe_E(), half3.m184getZSjiOe_E(), s, (DefaultConstructorMarker) null);
        half3.getClass();
    }

    public /* synthetic */ Half4(Half3 half3, short s, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(half3, (i & 2) != 0 ? Half.INSTANCE.m140getPOSITIVE_ZEROSjiOe_E() : s, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Half4(Half4 half4) {
        this(half4.x, half4.y, half4.z, half4.w, (DefaultConstructorMarker) null);
        half4.getClass();
    }
}
