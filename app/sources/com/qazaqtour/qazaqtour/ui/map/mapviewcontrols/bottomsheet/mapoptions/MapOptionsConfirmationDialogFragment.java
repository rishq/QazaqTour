package com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions;

import android.os.Parcel;
import android.os.Parcelable;
import com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment;
import defpackage.coi;
import defpackage.cvt;
import defpackage.d6e;
import defpackage.elv;
import defpackage.f2i;
import defpackage.f6s;
import defpackage.fbu;
import defpackage.gsv;
import defpackage.j6k;
import defpackage.jg3;
import defpackage.k530;
import defpackage.myh;
import defpackage.ntk;
import defpackage.pbf;
import defpackage.pk5;
import defpackage.q6p;
import defpackage.qk5;
import defpackage.r3j;
import defpackage.rk5;
import defpackage.rr4;
import defpackage.v5j;
import defpackage.wce;
import defpackage.xvh;
import defpackage.yjx;
import defpackage.zz1;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment;", "Lcom/qazaqtour/denali/compose/dialog/ComposeHostDialogFragment;", "<init>", "()V", "Parameters", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MapOptionsConfirmationDialogFragment extends ComposeHostDialogFragment {
    public Function1 s = new r3j((byte) 23);
    public Function1 t = new r3j((byte) 24);
    public final xvh u = myh.a(f2i.NONE, new j6k(this, 7));

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\bw\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\rÊ\u0001\u0002\b\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters;", "Landroid/os/Parcelable;", "DeleteMapDownload", "CancelMapDownload", "DeleteParkDownload", "CancelParkDownload", "DeleteAreaDownload", "CancelAreaDownload", "Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters$CancelAreaDownload;", "Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters$CancelMapDownload;", "Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters$CancelParkDownload;", "Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters$DeleteAreaDownload;", "Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters$DeleteMapDownload;", "Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters$DeleteParkDownload;", "app", "Lkotlinx/parcelize/Parcelize;"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface Parameters extends Parcelable {

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters$CancelAreaDownload;", "Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class CancelAreaDownload implements Parameters {
            public static final Parcelable.Creator<CancelAreaDownload> CREATOR = new a();
            public final ArrayList b;

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
            public static final class a implements Parcelable.Creator<CancelAreaDownload> {
                @Override // android.os.Parcelable.Creator
                public final CancelAreaDownload createFromParcel(Parcel parcel) {
                    parcel.getClass();
                    Parcelable.Creator<CancelAreaDownload> creator = CancelAreaDownload.CREATOR;
                    ArrayList arrayList = new ArrayList();
                    parcel.readList(arrayList, Long.TYPE.getClassLoader());
                    return new CancelAreaDownload(arrayList);
                }

                @Override // android.os.Parcelable.Creator
                public final CancelAreaDownload[] newArray(int i) {
                    return new CancelAreaDownload[i];
                }
            }

            public CancelAreaDownload(ArrayList arrayList) {
                this.b = arrayList;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof CancelAreaDownload) && this.b.equals(((CancelAreaDownload) obj).b);
            }

            public final int hashCode() {
                return this.b.hashCode();
            }

            public final String toString() {
                return coi.j("CancelAreaDownload(areaId=", ")", this.b);
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.writeList(this.b);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters$CancelMapDownload;", "Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class CancelMapDownload implements Parameters {
            public static final Parcelable.Creator<CancelMapDownload> CREATOR = new a();
            public final long b;
            public final String c;

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
            public static final class a implements Parcelable.Creator<CancelMapDownload> {
                @Override // android.os.Parcelable.Creator
                public final CancelMapDownload createFromParcel(Parcel parcel) {
                    parcel.getClass();
                    long j = parcel.readLong();
                    String string = parcel.readString();
                    if (string == null) {
                        string = "";
                    }
                    return new CancelMapDownload(j, string);
                }

                @Override // android.os.Parcelable.Creator
                public final CancelMapDownload[] newArray(int i) {
                    return new CancelMapDownload[i];
                }
            }

            public CancelMapDownload(long j, String str) {
                str.getClass();
                this.b = j;
                this.c = str;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof CancelMapDownload)) {
                    return false;
                }
                CancelMapDownload cancelMapDownload = (CancelMapDownload) obj;
                return this.b == cancelMapDownload.b && Intrinsics.f(this.c, cancelMapDownload.c);
            }

            public final int hashCode() {
                return this.c.hashCode() + (Long.hashCode(this.b) * 31);
            }

            public final String toString() {
                StringBuilder sbS = rr4.s(this.b, "CancelMapDownload(mapLocalId=", ", layerUid=", this.c);
                sbS.append(")");
                return sbS.toString();
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.getClass();
                parcel.writeLong(this.b);
                parcel.writeString(this.c);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters$CancelParkDownload;", "Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class CancelParkDownload implements Parameters {
            public static final Parcelable.Creator<CancelParkDownload> CREATOR = new a();
            public final long b;

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
            public static final class a implements Parcelable.Creator<CancelParkDownload> {
                @Override // android.os.Parcelable.Creator
                public final CancelParkDownload createFromParcel(Parcel parcel) {
                    parcel.getClass();
                    return new CancelParkDownload(parcel.readLong());
                }

                @Override // android.os.Parcelable.Creator
                public final CancelParkDownload[] newArray(int i) {
                    return new CancelParkDownload[i];
                }
            }

            public CancelParkDownload(long j) {
                this.b = j;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof CancelParkDownload) && q6p.b(this.b, ((CancelParkDownload) obj).b);
            }

            public final int hashCode() {
                return Long.hashCode(this.b);
            }

            public final String toString() {
                return d6e.B("CancelParkDownload(parkCanonicalId=", q6p.d(this.b), ")");
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.getClass();
                parcel.writeLong(this.b);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters$DeleteAreaDownload;", "Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class DeleteAreaDownload implements Parameters {
            public static final Parcelable.Creator<DeleteAreaDownload> CREATOR = new a();
            public final ArrayList b;
            public final ArrayList c;

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
            public static final class a implements Parcelable.Creator<DeleteAreaDownload> {
                @Override // android.os.Parcelable.Creator
                public final DeleteAreaDownload createFromParcel(Parcel parcel) {
                    parcel.getClass();
                    Parcelable.Creator<DeleteAreaDownload> creator = DeleteAreaDownload.CREATOR;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    parcel.readList(arrayList, Long.TYPE.getClassLoader());
                    parcel.readList(arrayList2, String.class.getClassLoader());
                    return new DeleteAreaDownload(arrayList, arrayList2);
                }

                @Override // android.os.Parcelable.Creator
                public final DeleteAreaDownload[] newArray(int i) {
                    return new DeleteAreaDownload[i];
                }
            }

            public DeleteAreaDownload(ArrayList arrayList, ArrayList arrayList2) {
                this.b = arrayList;
                this.c = arrayList2;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof DeleteAreaDownload)) {
                    return false;
                }
                DeleteAreaDownload deleteAreaDownload = (DeleteAreaDownload) obj;
                return this.b.equals(deleteAreaDownload.b) && this.c.equals(deleteAreaDownload.c);
            }

            public final int hashCode() {
                return this.c.hashCode() + (this.b.hashCode() * 31);
            }

            public final String toString() {
                return "DeleteAreaDownload(areaIds=" + this.b + ", areaNames=" + this.c + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.writeList(this.b);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters$DeleteMapDownload;", "Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class DeleteMapDownload implements Parameters {
            public static final Parcelable.Creator<DeleteMapDownload> CREATOR = new a();
            public final long b;
            public final ntk c;
            public final String d;
            public final boolean e;

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
            public static final class a implements Parcelable.Creator<DeleteMapDownload> {
                @Override // android.os.Parcelable.Creator
                public final DeleteMapDownload createFromParcel(Parcel parcel) {
                    parcel.getClass();
                    long j = parcel.readLong();
                    ntk ntkVar = new ntk(parcel.readDouble());
                    String string = parcel.readString();
                    if (string == null) {
                        string = "";
                    }
                    return new DeleteMapDownload(j, ntkVar, string, cvt.C(parcel));
                }

                @Override // android.os.Parcelable.Creator
                public final DeleteMapDownload[] newArray(int i) {
                    return new DeleteMapDownload[i];
                }
            }

            public DeleteMapDownload(long j, ntk ntkVar, String str, boolean z) {
                str.getClass();
                this.b = j;
                this.c = ntkVar;
                this.d = str;
                this.e = z;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof DeleteMapDownload)) {
                    return false;
                }
                DeleteMapDownload deleteMapDownload = (DeleteMapDownload) obj;
                return this.b == deleteMapDownload.b && this.c.equals(deleteMapDownload.c) && Intrinsics.f(this.d, deleteMapDownload.d) && this.e == deleteMapDownload.e;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.e) + fbu.a(jg3.a(this.c.a, Long.hashCode(this.b) * 31, 31), 31, this.d);
            }

            public final String toString() {
                return "DeleteMapDownload(mapLocalId=" + this.b + ", downloadSizeMb=" + this.c + ", layerUid=" + this.d + ", mapLayerIsSupported=" + this.e + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.writeLong(this.b);
                parcel.writeDouble(this.c.a);
                parcel.writeString(this.d);
                parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters$DeleteParkDownload;", "Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class DeleteParkDownload implements Parameters {
            public static final Parcelable.Creator<DeleteParkDownload> CREATOR = new a();
            public final long b;
            public final ntk c;

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
            public static final class a implements Parcelable.Creator<DeleteParkDownload> {
                @Override // android.os.Parcelable.Creator
                public final DeleteParkDownload createFromParcel(Parcel parcel) {
                    parcel.getClass();
                    return new DeleteParkDownload(parcel.readLong(), new ntk(parcel.readDouble()));
                }

                @Override // android.os.Parcelable.Creator
                public final DeleteParkDownload[] newArray(int i) {
                    return new DeleteParkDownload[i];
                }
            }

            public DeleteParkDownload(long j, ntk ntkVar) {
                ntkVar.getClass();
                this.b = j;
                this.c = ntkVar;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof DeleteParkDownload)) {
                    return false;
                }
                DeleteParkDownload deleteParkDownload = (DeleteParkDownload) obj;
                return q6p.b(this.b, deleteParkDownload.b) && Intrinsics.f(this.c, deleteParkDownload.c);
            }

            public final int hashCode() {
                return Double.hashCode(this.c.a) + (Long.hashCode(this.b) * 31);
            }

            public final String toString() {
                return "DeleteParkDownload(parkCanonicalId=" + q6p.d(this.b) + ", downloadSizeMb=" + this.c + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i) {
                parcel.getClass();
                parcel.getClass();
                parcel.writeLong(this.b);
                parcel.writeDouble(this.c.a);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.qazaqtour.denali.compose.dialog.ComposeHostDialogFragment
    public final void d0(rk5 rk5Var, int i) {
        zz1 zz1Var;
        ntk ntkVar;
        gsv gsvVar = gsv.e;
        elv elvVar = elv.n;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1246920473);
        byte b = 4;
        byte b2 = 2;
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        byte b3 = 1;
        byte b4 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Parameters parametersG0 = g0();
            if (parametersG0 != null) {
                boolean z = parametersG0 instanceof Parameters.CancelMapDownload;
                pk5 pk5Var = qk5.a;
                if (z || (parametersG0 instanceof Parameters.DeleteMapDownload)) {
                    wceVar.F0(-5295616);
                    Parameters parametersG1 = g0();
                    boolean zJ = wceVar.j(this);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new j6k(this, b4);
                        wceVar.R0(objO0);
                    }
                    Function0 function0 = (Function0) objO0;
                    boolean zJ2 = wceVar.j(this);
                    Object objO1 = wceVar.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new j6k(this, b3);
                        wceVar.R0(objO1);
                    }
                    Function0 function1 = (Function0) objO1;
                    boolean zJ3 = wceVar.j(this);
                    Object objO2 = wceVar.o0();
                    if (zJ3 || objO2 == pk5Var) {
                        objO2 = new j6k(this, b2);
                        wceVar.R0(objO2);
                    }
                    k.a(parametersG1, function0, function1, (Function0) objO2, wceVar, 0);
                    wceVar.w(false);
                } else if (parametersG0 instanceof Parameters.CancelParkDownload) {
                    wceVar.F0(-163788653);
                    boolean zJ4 = wceVar.j(this);
                    Object objO3 = wceVar.o0();
                    if (zJ4 || objO3 == pk5Var) {
                        objO3 = new j6k(this, (byte) 3);
                        wceVar.R0(objO3);
                    }
                    Function0 function2 = (Function0) objO3;
                    boolean zJ5 = wceVar.j(this);
                    Object objO4 = wceVar.o0();
                    if (zJ5 || objO4 == pk5Var) {
                        objO4 = new j6k(this, b);
                        wceVar.R0(objO4);
                    }
                    Function0 function3 = (Function0) objO4;
                    Object objO5 = wceVar.o0();
                    if (objO5 == pk5Var) {
                        objO5 = new v5j((byte) 20);
                        wceVar.R0(objO5);
                    }
                    elvVar.w(function2, function3, (Function0) objO5, wceVar, 3456);
                    wceVar = wceVar;
                    wceVar.w(false);
                } else if (parametersG0 instanceof Parameters.DeleteParkDownload) {
                    wceVar.F0(-163361938);
                    boolean zJ6 = wceVar.j(this);
                    Object objO6 = wceVar.o0();
                    if (zJ6 || objO6 == pk5Var) {
                        objO6 = new j6k(this, (byte) 5);
                        wceVar.R0(objO6);
                    }
                    Function0 function4 = (Function0) objO6;
                    boolean zJ7 = wceVar.j(this);
                    Object objO7 = wceVar.o0();
                    if (zJ7 || objO7 == pk5Var) {
                        objO7 = new j6k(this, (byte) 6);
                        wceVar.R0(objO7);
                    }
                    Function0 function5 = (Function0) objO7;
                    Object objO8 = wceVar.o0();
                    if (objO8 == pk5Var) {
                        objO8 = new v5j((byte) 21);
                        wceVar.R0(objO8);
                    }
                    Function0 function6 = (Function0) objO8;
                    Parameters parametersG2 = g0();
                    Parameters.DeleteParkDownload deleteParkDownload = parametersG2 instanceof Parameters.DeleteParkDownload ? (Parameters.DeleteParkDownload) parametersG2 : null;
                    elvVar.F(function4, function5, function6, (deleteParkDownload == null || (ntkVar = deleteParkDownload.c) == null) ? 0.0d : ntkVar.a, wceVar, 24960);
                    wceVar = wceVar;
                    wceVar.w(false);
                } else if (parametersG0 instanceof Parameters.CancelAreaDownload) {
                    wceVar.F0(-5249540);
                    boolean zJ8 = wceVar.j(this);
                    Object objO9 = wceVar.o0();
                    if (zJ8 || objO9 == pk5Var) {
                        objO9 = new j6k(this, (byte) 8);
                        wceVar.R0(objO9);
                    }
                    Function0 function7 = (Function0) objO9;
                    boolean zJ9 = wceVar.j(this);
                    Object objO10 = wceVar.o0();
                    if (zJ9 || objO10 == pk5Var) {
                        objO10 = new j6k(this, (byte) 9);
                        wceVar.R0(objO10);
                    }
                    Function0 function8 = (Function0) objO10;
                    Object objO11 = wceVar.o0();
                    if (objO11 == pk5Var) {
                        objO11 = new v5j((byte) 22);
                        wceVar.R0(objO11);
                    }
                    gsvVar.m(function7, function8, (Function0) objO11, wceVar, 3456);
                    wceVar.w(false);
                } else if (parametersG0 instanceof Parameters.DeleteAreaDownload) {
                    wceVar.F0(-162373100);
                    Parameters parametersG3 = g0();
                    parametersG3.getClass();
                    Parameters.DeleteAreaDownload deleteAreaDownload = (Parameters.DeleteAreaDownload) parametersG3;
                    ArrayList arrayList = deleteAreaDownload.b;
                    String str = (String) CollectionsKt.U(deleteAreaDownload.c);
                    if (arrayList.size() == 1) {
                        zz1Var = zz1.RemoveTrailInArea;
                    } else {
                        if (arrayList.size() <= 1) {
                            k530.f("MapOptionsConfirmationDialogFragment - Invalid areaId");
                            return;
                        }
                        zz1Var = zz1.RemoveTrailInMultipleAreas;
                    }
                    zz1 zz1Var2 = zz1Var;
                    boolean zJ10 = wceVar.j(this);
                    Object objO12 = wceVar.o0();
                    if (zJ10 || objO12 == pk5Var) {
                        objO12 = new j6k(this, (byte) 10);
                        wceVar.R0(objO12);
                    }
                    Function0 function9 = (Function0) objO12;
                    boolean zJ11 = wceVar.j(this);
                    Object objO13 = wceVar.o0();
                    if (zJ11 || objO13 == pk5Var) {
                        objO13 = new j6k(this, (byte) 11);
                        wceVar.R0(objO13);
                    }
                    Function0 function10 = (Function0) objO13;
                    Object objO14 = wceVar.o0();
                    if (objO14 == pk5Var) {
                        objO14 = new v5j((byte) 23);
                        wceVar.R0(objO14);
                    }
                    gsvVar.p(str, zz1Var2, function9, function10, (Function0) objO14, wceVar, 221184);
                    wceVar.w(false);
                }
            }
            throw yjx.p(wceVar, -5297073, false);
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pbf(this, i, (byte) 25);
        }
    }

    public final Parameters g0() {
        return (Parameters) this.u.getValue();
    }
}
