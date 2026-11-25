package defpackage;

import android.net.Uri;
import androidx.fragment.app.q;
import com.alltrails.alltrails.community.connections.connectionrequestspage.ConnectionRequestsFragment;
import com.alltrails.alltrails.community.connections.connectpage.ConnectionsFragment;
import com.alltrails.alltrails.community.connections.integrations.permission.ConnectionIntegrationsFragmentConfig;
import com.alltrails.alltrails.ui.connections.ConnectionsListFragment;
import com.alltrails.alltrails.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogConfig;
import com.alltrails.alltrails.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogFragment;
import com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogConfig;
import com.alltrails.cmty.collab.lists.ui.dialog.CollaboratorActionModalDialogFragment;
import com.alltrails.cmty.collab.lists.ui.dialog.a;
import com.canhub.cropper.CropImageActivity;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.File;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ft4 extends v4e implements Function1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ft4(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        Collection collection;
        lb10 w3lVar;
        Object value;
        vy6 vy6Var;
        qx6 qx6VarA;
        tfg tfgVar;
        int i = 1;
        switch (this.b) {
            case 0:
                CollabListActionModalDialogConfig collabListActionModalDialogConfig = (CollabListActionModalDialogConfig) obj;
                collabListActionModalDialogConfig.getClass();
                ((gt4) this.receiver).getClass();
                CollabListActionModalDialogFragment collabListActionModalDialogFragment = new CollabListActionModalDialogFragment();
                collabListActionModalDialogFragment.setArguments(ut3.X(new Pair("CollabListActionModalDialog.ArgKeys.Config", collabListActionModalDialogConfig)));
                return collabListActionModalDialogFragment;
            case 1:
                CollabListActionModalDialogConfig collabListActionModalDialogConfig2 = (CollabListActionModalDialogConfig) obj;
                collabListActionModalDialogConfig2.getClass();
                ((gt4) this.receiver).getClass();
                CollabListActionModalDialogFragment collabListActionModalDialogFragment2 = new CollabListActionModalDialogFragment();
                collabListActionModalDialogFragment2.setArguments(ut3.X(new Pair("CollabListActionModalDialog.ArgKeys.Config", collabListActionModalDialogConfig2)));
                return collabListActionModalDialogFragment2;
            case 2:
                CollaboratorActionModalDialogConfig collaboratorActionModalDialogConfig = (CollaboratorActionModalDialogConfig) obj;
                collaboratorActionModalDialogConfig.getClass();
                ((a) this.receiver).getClass();
                CollaboratorActionModalDialogFragment collaboratorActionModalDialogFragment = new CollaboratorActionModalDialogFragment();
                collaboratorActionModalDialogFragment.setArguments(ut3.X(new Pair("CollaboratorActionModalDialogFragment.ArgKeys.Config", collaboratorActionModalDialogConfig)));
                return collaboratorActionModalDialogFragment;
            case 3:
                long j = ((h0t) obj).a;
                bw4 bw4Var = (bw4) this.receiver;
                bw4Var.getClass();
                ln1.f0(a930.G(bw4Var), null, null, new xb1(bw4Var, (Continuation) null, bw4Var, j), 3);
                return Unit.a;
            case 4:
                return Boolean.valueOf(((a64) this.receiver).a((b40) obj));
            case 5:
                aa9.a(((i75) this.receiver).j, ((Boolean) obj).booleanValue());
                return Unit.a;
            case 6:
                e35 e35Var = (e35) obj;
                e35Var.getClass();
                dl20 dl20Var = ((la5) this.receiver).d;
                dl20Var.getClass();
                ba5 ba5Var = new ba5(e35Var);
                qxa qxaVar = dl20Var.c;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(ba5Var);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) ba5Var, (Continuation) null, (byte) 29), 3);
                return Unit.a;
            case 7:
                String str = (String) obj;
                str.getClass();
                com.alltrails.alltrails.community.connections.integrations.permission.a aVar = (com.alltrails.alltrails.community.connections.integrations.permission.a) this.receiver;
                aVar.getClass();
                d0e d0eVar = aVar.c;
                d0eVar.getClass();
                cl20 cl20Var = d0eVar.d;
                ((kw5) d0eVar.c).getClass();
                kw5 kw5Var = aVar.e;
                ConnectionIntegrationsFragmentConfig.Facebook facebook = new ConnectionIntegrationsFragmentConfig.Facebook(((ow5) aVar.d.U4()).c.getB(), str);
                kw5Var.getClass();
                cl20Var.b(new mw5(facebook));
                return Unit.a;
            case 8:
                ((Function1) this.receiver).invoke(Long.valueOf(((Number) obj).longValue()));
                return Unit.a;
            case 9:
                long jLongValue = ((Number) obj).longValue();
                fy5 fy5Var = (fy5) this.receiver;
                fy5Var.getClass();
                d0e d0eVar2 = fy5Var.c;
                d0eVar2.getClass();
                cl20 cl20Var2 = d0eVar2.d;
                ((vx5) d0eVar2.c).getClass();
                fy5Var.f.getClass();
                cl20Var2.b(new xx5(jLongValue, (byte) 0));
                return Unit.a;
            case 10:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                nz5 nz5Var = (nz5) this.receiver;
                ea9 ea9Var = ((oz5) nz5Var.t.getValue()).b;
                ba9 ba9Var = ea9Var instanceof ba9 ? (ba9) ea9Var : null;
                boolean z = ba9Var != null ? ba9Var.c : false;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                do6 do6Var = do6.ACTIVITY_EXPORT;
                if (zBooleanValue) {
                    linkedHashSet.add(do6Var);
                }
                do6 do6Var2 = do6.COURSE_IMPORT;
                if (z) {
                    linkedHashSet.add(do6Var2);
                }
                nz5Var.O6(CollectionsKt.M0(linkedHashSet));
                return Unit.a;
            case 11:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                nz5 nz5Var2 = (nz5) this.receiver;
                ea9 ea9Var2 = ((oz5) nz5Var2.t.getValue()).b;
                ba9 ba9Var2 = ea9Var2 instanceof ba9 ? (ba9) ea9Var2 : null;
                boolean z2 = ba9Var2 != null ? ba9Var2.b : false;
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                do6 do6Var3 = do6.ACTIVITY_EXPORT;
                if (z2) {
                    linkedHashSet2.add(do6Var3);
                }
                do6 do6Var4 = do6.COURSE_IMPORT;
                if (zBooleanValue2) {
                    linkedHashSet2.add(do6Var4);
                }
                nz5Var2.O6(CollectionsKt.M0(linkedHashSet2));
                return Unit.a;
            case 12:
                long jLongValue2 = ((Number) obj).longValue();
                q activity = ((ConnectionRequestsFragment) this.receiver).getActivity();
                z13 z13Var = activity instanceof z13 ? (z13) activity : null;
                if (z13Var != null) {
                    z13Var.D(jLongValue2, null);
                }
                return Unit.a;
            case 13:
                long jLongValue3 = ((Number) obj).longValue();
                ConnectionsFragment connectionsFragment = (ConnectionsFragment) this.receiver;
                vs5 vs5Var = ConnectionsFragment.r;
                q activity2 = connectionsFragment.getActivity();
                z13 z13Var2 = activity2 instanceof z13 ? (z13) activity2 : null;
                if (z13Var2 != null) {
                    z13Var2.D(jLongValue3, null);
                }
                return Unit.a;
            case 14:
                long jLongValue4 = ((Number) obj).longValue();
                ConnectionsListFragment connectionsListFragment = (ConnectionsListFragment) this.receiver;
                fv5 fv5Var = ConnectionsListFragment.o;
                q activity3 = connectionsListFragment.getActivity();
                z13 z13Var3 = activity3 instanceof z13 ? (z13) activity3 : null;
                if (z13Var3 != null) {
                    z13Var3.D(jLongValue4, null);
                }
                return Unit.a;
            case 15:
                ps6 ps6Var = (ps6) obj;
                ps6Var.getClass();
                fs6 fs6Var = (fs6) this.receiver;
                e6x e6xVar = fs6Var.f;
                Continuation continuation = null;
                if (ps6Var.equals(ks6.a)) {
                    y1x y1xVar = fs6Var.j;
                    if (y1xVar != null) {
                        y1xVar.a(null);
                    }
                    fs6Var.j = null;
                    e6xVar.m(null, gs6.a);
                } else if (ps6Var.equals(ms6.a)) {
                    Object value2 = e6xVar.getValue();
                    hs6 hs6Var = value2 instanceof hs6 ? (hs6) value2 : null;
                    if (hs6Var != null && hs6Var.i) {
                        String string = StringsKt.r0(hs6Var.d).toString();
                        ctf ctfVarA = hs6Var.a.a();
                        LocalDate localDate = hs6Var.e;
                        LocalTime localTime = hs6Var.f;
                        ZoneId zoneId = hs6Var.c;
                        String string2 = StringsKt.r0(hs6Var.g).toString();
                        qsf qsfVar = new qsf(string, ctfVarA, localDate, localTime, zoneId, StringsKt.T(string2) ? null : string2);
                        e6xVar.m(null, hs6.a(hs6Var, null, null, null, null, true, ModuleDescriptor.MODULE_VERSION));
                        y1x y1xVar2 = fs6Var.j;
                        if (y1xVar2 != null) {
                            y1xVar2.a(null);
                        }
                        fs6Var.j = ln1.f0(a930.G(fs6Var), null, null, new yz0(hs6Var, fs6Var, qsfVar, continuation, (byte) 1), 3);
                    }
                } else if (ps6Var instanceof os6) {
                    Object value3 = e6xVar.getValue();
                    hs6 hs6Var2 = value3 instanceof hs6 ? (hs6) value3 : null;
                    if (hs6Var2 != null) {
                        e6xVar.m(null, hs6.a(hs6Var2, ((os6) ps6Var).a, null, null, null, false, 247));
                    }
                } else if (ps6Var instanceof js6) {
                    Object value4 = e6xVar.getValue();
                    hs6 hs6Var3 = value4 instanceof hs6 ? (hs6) value4 : null;
                    if (hs6Var3 != null) {
                        e6xVar.m(null, hs6.a(hs6Var3, null, ((js6) ps6Var).a, null, null, false, 239));
                    }
                } else if (ps6Var instanceof ns6) {
                    Object value5 = e6xVar.getValue();
                    hs6 hs6Var4 = value5 instanceof hs6 ? (hs6) value5 : null;
                    if (hs6Var4 != null) {
                        e6xVar.m(null, hs6.a(hs6Var4, null, null, ((ns6) ps6Var).a, null, false, 223));
                    }
                } else {
                    if (!(ps6Var instanceof ls6)) {
                        k530.a();
                        return null;
                    }
                    Object value6 = e6xVar.getValue();
                    hs6 hs6Var5 = value6 instanceof hs6 ? (hs6) value6 : null;
                    if (hs6Var5 != null) {
                        e6xVar.m(null, hs6.a(hs6Var5, null, null, null, ((ls6) ps6Var).a, false, 191));
                    }
                }
                return Unit.a;
            case 16:
                pw6 pw6Var = (pw6) obj;
                pw6Var.getClass();
                CropImageActivity cropImageActivity = (CropImageActivity) this.receiver;
                int i2 = CropImageActivity.j;
                cropImageActivity.getClass();
                int i3 = qw6.a[pw6Var.ordinal()];
                if (i3 == 1) {
                    File fileCreateTempFile = File.createTempFile("tmp_image_file", ".png", cropImageActivity.getCacheDir());
                    fileCreateTempFile.createNewFile();
                    fileCreateTempFile.deleteOnExit();
                    Uri uriN = ta20.N(cropImageActivity, fileCreateTempFile);
                    cropImageActivity.g = uriN;
                    cropImageActivity.i.a(uriN, null);
                } else if (i3 == 2) {
                    cropImageActivity.h.a("image/*", null);
                }
                return Unit.a;
            case 17:
                pr4 pr4Var = (pr4) obj;
                pr4Var.getClass();
                uy6 uy6Var = (uy6) this.receiver;
                uy6Var.getClass();
                e6x e6xVar2 = uy6Var.j;
                tfg tfgVar2 = ((vy6) e6xVar2.getValue()).g;
                IntRange intRange = new IntRange((int) ((Number) pr4Var.f()).floatValue(), (int) ((Number) pr4Var.l()).floatValue(), 1);
                List<cuq> list = tfgVar2.b;
                if (list.isEmpty()) {
                    collection = y9a.b;
                } else {
                    ArrayList arrayList = new ArrayList();
                    int length = 0;
                    for (cuq cuqVar : list) {
                        IntRange intRange2 = new IntRange(intRange.b - length, intRange.c - length, i);
                        double[][] dArr = cuqVar.a;
                        ArrayList arrayList2 = new ArrayList();
                        int length2 = dArr.length;
                        int i4 = 0;
                        int i5 = 0;
                        while (i4 < length2) {
                            double[] dArr2 = dArr[i4];
                            int i6 = i5 + 1;
                            if (i5 <= intRange2.c && intRange2.b <= i5) {
                                arrayList2.add(dArr2);
                            }
                            i4++;
                            i5 = i6;
                        }
                        cuq cuqVar2 = (arrayList2.isEmpty() ? null : arrayList2) != null ? new cuq((double[][]) arrayList2.toArray(new double[0][]), cuqVar.b) : null;
                        length += cuqVar.a.length;
                        if (cuqVar2 != null) {
                            arrayList.add(cuqVar2);
                        }
                        i = 1;
                    }
                    collection = arrayList;
                }
                tfg tfgVarC0 = isg.c0(collection);
                uy6Var.h.getClass();
                double dA = wse.a(tfgVarC0);
                int i7 = ry6.a[uy6Var.g.k().ordinal()];
                if (i7 == 1) {
                    w3lVar = new w3l(0.01d);
                } else {
                    if (i7 != 2) {
                        k530.a();
                        return null;
                    }
                    w3lVar = new xih(0.01d);
                }
                if (Double.compare(dA, w3lVar.f()) >= 0) {
                    do {
                        value = e6xVar2.getValue();
                        vy6Var = (vy6) value;
                        px6 px6Var = uy6Var.e;
                        tfg tfgVar3 = vy6Var.g;
                        n3l n3lVar = new n3l(dA);
                        n3l n3lVar2 = vy6Var.e;
                        wu9 wu9Var = vy6Var.f;
                        vok vokVar = vy6Var.d;
                        px6Var.getClass();
                        qx6VarA = px6.a(tfgVar3, tfgVarC0, n3lVar, n3lVar2, wu9Var, vokVar, pr4Var);
                        zx6 zx6Var = uy6Var.f;
                        tfgVar = vy6Var.g;
                        zx6Var.getClass();
                    } while (!e6xVar2.k(value, vy6.a(vy6Var, null, qx6VarA, zx6.a(tfgVar, tfgVarC0), null, null, null, null, tfgVarC0, false, false, false, null, false, 8057)));
                }
                return Unit.a;
            case 18:
                y37 y37Var = (y37) obj;
                y37Var.getClass();
                ((f47) this.receiver).C6(y37Var);
                return Unit.a;
            case 19:
                ((t77) this.receiver).l(((Boolean) obj).booleanValue());
                return Unit.a;
            case 20:
                String str2 = (String) obj;
                str2.getClass();
                ((t77) this.receiver).J3(str2);
                return Unit.a;
            case 21:
                com.alltrails.alltrails.community.service.privacy.a aVar2 = (com.alltrails.alltrails.community.service.privacy.a) obj;
                aVar2.getClass();
                ((t77) this.receiver).C0(aVar2);
                return Unit.a;
            case 22:
                ((t77) this.receiver).L5(((d50) obj).a);
                return Unit.a;
            case 23:
                h40 h40Var = (h40) obj;
                h40Var.getClass();
                ((t77) this.receiver).D1(h40Var);
                return Unit.a;
            case 24:
                h40 h40Var2 = (h40) obj;
                h40Var2.getClass();
                ((t77) this.receiver).J5(h40Var2);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((lf7) this.receiver).t0((f7w) obj);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                wb5 wb5Var = (wb5) obj;
                wb5Var.getClass();
                ((lf7) this.receiver).Q(wb5Var);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ed7 ed7Var = (ed7) obj;
                ed7Var.getClass();
                ((lf7) this.receiver).V2(ed7Var);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((lf7) this.receiver).G1(((q0u) obj).a);
                return Unit.a;
            default:
                x8k x8kVar = (x8k) obj;
                x8kVar.getClass();
                ((lf7) this.receiver).a0(x8kVar);
                return Unit.a;
        }
    }
}
