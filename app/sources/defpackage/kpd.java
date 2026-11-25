package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.PopupMenu;
import android.widget.Toast;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localponent.ConfirmationDialogFragment;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditActivity;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;
import com.alltrails.crop.recording.ui.CropRecordingActivity;
import com.alltrails.shared.tooltips.domain.Tooltip;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kpd implements PopupMenu.OnMenuItemClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kpd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        byte b = this.a;
        final byte b2 = 0;
        Object obj = this.b;
        final byte b3 = 1;
        switch (b) {
            case 0:
                s7c s7cVar = (s7c) obj;
                if (menuItem.getItemId() != 0) {
                    return false;
                }
                s7cVar.invoke();
                return true;
            case 1:
                final RecordingDetailFragment recordingDetailFragment = (RecordingDetailFragment) obj;
                cv5 cv5Var = RecordingDetailFragment.P;
                final Context context = recordingDetailFragment.getContext();
                if (context == null) {
                    return false;
                }
                int itemId = menuItem.getItemId();
                if (itemId == R.id.recording_details_menu_edit) {
                    recordingDetailFragment.h0(new Function1() { // from class: abs
                        /* JADX WARN: Code duplicated, block: B:40:0x00bc  */
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Long lValueOf;
                            i2l metadata;
                            String createdAt;
                            Instant instant;
                            ggz activity;
                            cck mapSummaryStats;
                            byte b4 = b2;
                            Context context2 = context;
                            RecordingDetailFragment recordingDetailFragment2 = recordingDetailFragment;
                            switch (b4) {
                                case 0:
                                    b40 b40Var = (b40) obj2;
                                    cv5 cv5Var2 = RecordingDetailFragment.P;
                                    b40Var.getClass();
                                    if (recordingDetailFragment2.u == null) {
                                        Intrinsics.l("recordingDetailLogger");
                                        throw null;
                                    }
                                    r01.d(s39.z("User_Edits_Recording"), null);
                                    int i = RecordingEditActivity.A;
                                    mcs mcsVar = new mcs(b40Var.getLocalId());
                                    Intent intent = new Intent(context2, (Class<?>) RecordingEditActivity.class);
                                    intent.putExtra("this is the recording id key", mcsVar);
                                    recordingDetailFragment2.startActivityForResult(intent, 6039);
                                    return Unit.a;
                                case 1:
                                    b40 b40Var2 = (b40) obj2;
                                    cv5 cv5Var3 = RecordingDetailFragment.P;
                                    b40Var2.getClass();
                                    dfs dfsVarE0 = recordingDetailFragment2.e0();
                                    b40 b40Var3 = ((ecs) dfsVarE0.y.b.getValue()).c;
                                    Long lValueOf2 = b40Var3 != null ? Long.valueOf(b40Var3.getRemoteId()) : null;
                                    Double distanceTotal = (b40Var3 == null || (mapSummaryStats = b40Var3.getMapSummaryStats()) == null) ? null : mapSummaryStats.getDistanceTotal();
                                    String uid = (b40Var3 == null || (activity = b40Var3.getActivity()) == null) ? null : activity.getUid();
                                    if (b40Var3 != null && (metadata = b40Var3.getMetadata()) != null && (createdAt = metadata.getCreatedAt()) != null) {
                                        try {
                                            instant = (Instant) DateTimeFormatter.ISO_DATE_TIME.parse(createdAt, new vty((byte) 2));
                                        } catch (DateTimeParseException e) {
                                            y.b("TimeUtil", "Error parsing date/time ".concat(createdAt), e);
                                            instant = null;
                                        }
                                        if (instant != null) {
                                            lValueOf = Long.valueOf(instant.toEpochMilli());
                                        } else {
                                            lValueOf = null;
                                        }
                                        break;
                                    } else {
                                        lValueOf = null;
                                    }
                                    if (lValueOf2 != null && distanceTotal != null && uid != null && lValueOf != null) {
                                        long jLongValue = lValueOf.longValue();
                                        double dDoubleValue = distanceTotal.doubleValue();
                                        long jLongValue2 = lValueOf2.longValue();
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        vu9 vu9Var = wu9.c;
                                        dfsVarE0.g.b(new iw6(new n3l(dDoubleValue).b(), zi3.B(uid), wu9.f(bb20.H0(jCurrentTimeMillis - jLongValue, cv9.MILLISECONDS)) / wu9.f(bb20.G0(1, cv9.HOURS)), String.valueOf(jLongValue2)));
                                    }
                                    ly6 ly6Var = recordingDetailFragment2.y;
                                    if (ly6Var == null) {
                                        Intrinsics.l("cropRecordingTooltipDismissalManager");
                                        throw null;
                                    }
                                    ly6Var.e.setValue(ly6Var, ly6.g[3], Boolean.TRUE);
                                    ((q5z) recordingDetailFragment2.B.getValue()).E6(a.c(Tooltip.RecordingDetail.CropRecording.INSTANCE));
                                    int i2 = CropRecordingActivity.i;
                                    tcs tcsVarA = jcs.a(tcs.Companion, b40Var2.getRemoteId(), b40Var2.getLocalId());
                                    Intent intent2 = new Intent(context2, (Class<?>) CropRecordingActivity.class);
                                    intent2.putExtra("recording_id", tcsVarA);
                                    recordingDetailFragment2.startActivityForResult(intent2, 6040);
                                    return Unit.a;
                                default:
                                    b40 b40Var4 = (b40) obj2;
                                    cv5 cv5Var4 = RecordingDetailFragment.P;
                                    b40Var4.getClass();
                                    k8j location = b40Var4.getLocation();
                                    if (location != null) {
                                        ykg ykgVar = recordingDetailFragment2.p;
                                        if (ykgVar == null) {
                                            Intrinsics.l("openDirectionsChooserUseCase");
                                            throw null;
                                        }
                                        double lat = location.getLat();
                                        double lng = location.getLng();
                                        Context context3 = context;
                                        if (ykgVar.d(context3, lat, lng) instanceof r8o) {
                                            Toast.makeText(context3, R.string.message_map_support_not_present, 0).show();
                                        }
                                    }
                                    return Unit.a;
                            }
                        }
                    });
                } else if (itemId == R.id.recording_details_menu_crop_activity) {
                    recordingDetailFragment.h0(new Function1() { // from class: abs
                        /* JADX WARN: Code duplicated, block: B:40:0x00bc  */
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Long lValueOf;
                            i2l metadata;
                            String createdAt;
                            Instant instant;
                            ggz activity;
                            cck mapSummaryStats;
                            byte b4 = b3;
                            Context context2 = context;
                            RecordingDetailFragment recordingDetailFragment2 = recordingDetailFragment;
                            switch (b4) {
                                case 0:
                                    b40 b40Var = (b40) obj2;
                                    cv5 cv5Var2 = RecordingDetailFragment.P;
                                    b40Var.getClass();
                                    if (recordingDetailFragment2.u == null) {
                                        Intrinsics.l("recordingDetailLogger");
                                        throw null;
                                    }
                                    r01.d(s39.z("User_Edits_Recording"), null);
                                    int i = RecordingEditActivity.A;
                                    mcs mcsVar = new mcs(b40Var.getLocalId());
                                    Intent intent = new Intent(context2, (Class<?>) RecordingEditActivity.class);
                                    intent.putExtra("this is the recording id key", mcsVar);
                                    recordingDetailFragment2.startActivityForResult(intent, 6039);
                                    return Unit.a;
                                case 1:
                                    b40 b40Var2 = (b40) obj2;
                                    cv5 cv5Var3 = RecordingDetailFragment.P;
                                    b40Var2.getClass();
                                    dfs dfsVarE0 = recordingDetailFragment2.e0();
                                    b40 b40Var3 = ((ecs) dfsVarE0.y.b.getValue()).c;
                                    Long lValueOf2 = b40Var3 != null ? Long.valueOf(b40Var3.getRemoteId()) : null;
                                    Double distanceTotal = (b40Var3 == null || (mapSummaryStats = b40Var3.getMapSummaryStats()) == null) ? null : mapSummaryStats.getDistanceTotal();
                                    String uid = (b40Var3 == null || (activity = b40Var3.getActivity()) == null) ? null : activity.getUid();
                                    if (b40Var3 != null && (metadata = b40Var3.getMetadata()) != null && (createdAt = metadata.getCreatedAt()) != null) {
                                        try {
                                            instant = (Instant) DateTimeFormatter.ISO_DATE_TIME.parse(createdAt, new vty((byte) 2));
                                        } catch (DateTimeParseException e) {
                                            y.b("TimeUtil", "Error parsing date/time ".concat(createdAt), e);
                                            instant = null;
                                        }
                                        if (instant != null) {
                                            lValueOf = Long.valueOf(instant.toEpochMilli());
                                        } else {
                                            lValueOf = null;
                                        }
                                        break;
                                    } else {
                                        lValueOf = null;
                                    }
                                    if (lValueOf2 != null && distanceTotal != null && uid != null && lValueOf != null) {
                                        long jLongValue = lValueOf.longValue();
                                        double dDoubleValue = distanceTotal.doubleValue();
                                        long jLongValue2 = lValueOf2.longValue();
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        vu9 vu9Var = wu9.c;
                                        dfsVarE0.g.b(new iw6(new n3l(dDoubleValue).b(), zi3.B(uid), wu9.f(bb20.H0(jCurrentTimeMillis - jLongValue, cv9.MILLISECONDS)) / wu9.f(bb20.G0(1, cv9.HOURS)), String.valueOf(jLongValue2)));
                                    }
                                    ly6 ly6Var = recordingDetailFragment2.y;
                                    if (ly6Var == null) {
                                        Intrinsics.l("cropRecordingTooltipDismissalManager");
                                        throw null;
                                    }
                                    ly6Var.e.setValue(ly6Var, ly6.g[3], Boolean.TRUE);
                                    ((q5z) recordingDetailFragment2.B.getValue()).E6(a.c(Tooltip.RecordingDetail.CropRecording.INSTANCE));
                                    int i2 = CropRecordingActivity.i;
                                    tcs tcsVarA = jcs.a(tcs.Companion, b40Var2.getRemoteId(), b40Var2.getLocalId());
                                    Intent intent2 = new Intent(context2, (Class<?>) CropRecordingActivity.class);
                                    intent2.putExtra("recording_id", tcsVarA);
                                    recordingDetailFragment2.startActivityForResult(intent2, 6040);
                                    return Unit.a;
                                default:
                                    b40 b40Var4 = (b40) obj2;
                                    cv5 cv5Var4 = RecordingDetailFragment.P;
                                    b40Var4.getClass();
                                    k8j location = b40Var4.getLocation();
                                    if (location != null) {
                                        ykg ykgVar = recordingDetailFragment2.p;
                                        if (ykgVar == null) {
                                            Intrinsics.l("openDirectionsChooserUseCase");
                                            throw null;
                                        }
                                        double lat = location.getLat();
                                        double lng = location.getLng();
                                        Context context3 = context;
                                        if (ykgVar.d(context3, lat, lng) instanceof r8o) {
                                            Toast.makeText(context3, R.string.message_map_support_not_present, 0).show();
                                        }
                                    }
                                    return Unit.a;
                            }
                        }
                    });
                } else {
                    final byte b4 = 2;
                    if (itemId == R.id.recording_details_menu_directions) {
                        recordingDetailFragment.h0(new Function1() { // from class: abs
                            /* JADX WARN: Code duplicated, block: B:40:0x00bc  */
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                Long lValueOf;
                                i2l metadata;
                                String createdAt;
                                Instant instant;
                                ggz activity;
                                cck mapSummaryStats;
                                byte b5 = b4;
                                Context context2 = context;
                                RecordingDetailFragment recordingDetailFragment2 = recordingDetailFragment;
                                switch (b5) {
                                    case 0:
                                        b40 b40Var = (b40) obj2;
                                        cv5 cv5Var2 = RecordingDetailFragment.P;
                                        b40Var.getClass();
                                        if (recordingDetailFragment2.u == null) {
                                            Intrinsics.l("recordingDetailLogger");
                                            throw null;
                                        }
                                        r01.d(s39.z("User_Edits_Recording"), null);
                                        int i = RecordingEditActivity.A;
                                        mcs mcsVar = new mcs(b40Var.getLocalId());
                                        Intent intent = new Intent(context2, (Class<?>) RecordingEditActivity.class);
                                        intent.putExtra("this is the recording id key", mcsVar);
                                        recordingDetailFragment2.startActivityForResult(intent, 6039);
                                        return Unit.a;
                                    case 1:
                                        b40 b40Var2 = (b40) obj2;
                                        cv5 cv5Var3 = RecordingDetailFragment.P;
                                        b40Var2.getClass();
                                        dfs dfsVarE0 = recordingDetailFragment2.e0();
                                        b40 b40Var3 = ((ecs) dfsVarE0.y.b.getValue()).c;
                                        Long lValueOf2 = b40Var3 != null ? Long.valueOf(b40Var3.getRemoteId()) : null;
                                        Double distanceTotal = (b40Var3 == null || (mapSummaryStats = b40Var3.getMapSummaryStats()) == null) ? null : mapSummaryStats.getDistanceTotal();
                                        String uid = (b40Var3 == null || (activity = b40Var3.getActivity()) == null) ? null : activity.getUid();
                                        if (b40Var3 != null && (metadata = b40Var3.getMetadata()) != null && (createdAt = metadata.getCreatedAt()) != null) {
                                            try {
                                                instant = (Instant) DateTimeFormatter.ISO_DATE_TIME.parse(createdAt, new vty((byte) 2));
                                            } catch (DateTimeParseException e) {
                                                y.b("TimeUtil", "Error parsing date/time ".concat(createdAt), e);
                                                instant = null;
                                            }
                                            if (instant != null) {
                                                lValueOf = Long.valueOf(instant.toEpochMilli());
                                            } else {
                                                lValueOf = null;
                                            }
                                            break;
                                        } else {
                                            lValueOf = null;
                                        }
                                        if (lValueOf2 != null && distanceTotal != null && uid != null && lValueOf != null) {
                                            long jLongValue = lValueOf.longValue();
                                            double dDoubleValue = distanceTotal.doubleValue();
                                            long jLongValue2 = lValueOf2.longValue();
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            vu9 vu9Var = wu9.c;
                                            dfsVarE0.g.b(new iw6(new n3l(dDoubleValue).b(), zi3.B(uid), wu9.f(bb20.H0(jCurrentTimeMillis - jLongValue, cv9.MILLISECONDS)) / wu9.f(bb20.G0(1, cv9.HOURS)), String.valueOf(jLongValue2)));
                                        }
                                        ly6 ly6Var = recordingDetailFragment2.y;
                                        if (ly6Var == null) {
                                            Intrinsics.l("cropRecordingTooltipDismissalManager");
                                            throw null;
                                        }
                                        ly6Var.e.setValue(ly6Var, ly6.g[3], Boolean.TRUE);
                                        ((q5z) recordingDetailFragment2.B.getValue()).E6(a.c(Tooltip.RecordingDetail.CropRecording.INSTANCE));
                                        int i2 = CropRecordingActivity.i;
                                        tcs tcsVarA = jcs.a(tcs.Companion, b40Var2.getRemoteId(), b40Var2.getLocalId());
                                        Intent intent2 = new Intent(context2, (Class<?>) CropRecordingActivity.class);
                                        intent2.putExtra("recording_id", tcsVarA);
                                        recordingDetailFragment2.startActivityForResult(intent2, 6040);
                                        return Unit.a;
                                    default:
                                        b40 b40Var4 = (b40) obj2;
                                        cv5 cv5Var4 = RecordingDetailFragment.P;
                                        b40Var4.getClass();
                                        k8j location = b40Var4.getLocation();
                                        if (location != null) {
                                            ykg ykgVar = recordingDetailFragment2.p;
                                            if (ykgVar == null) {
                                                Intrinsics.l("openDirectionsChooserUseCase");
                                                throw null;
                                            }
                                            double lat = location.getLat();
                                            double lng = location.getLng();
                                            Context context3 = context;
                                            if (ykgVar.d(context3, lat, lng) instanceof r8o) {
                                                Toast.makeText(context3, R.string.message_map_support_not_present, 0).show();
                                            }
                                        }
                                        return Unit.a;
                                }
                            }
                        });
                    } else if (itemId == R.id.recording_details_menu_navigate) {
                        recordingDetailFragment.h0(new zas(recordingDetailFragment, b4));
                    } else if (itemId == R.id.recording_details_menu_new_trail) {
                        recordingDetailFragment.h0(new zas(recordingDetailFragment, b3));
                    } else {
                        byte b5 = 5;
                        if (itemId == R.id.recording_details_menu_delete) {
                            if (recordingDetailFragment.getChildFragmentManager().F("ConfirmationDialogFragment") == null) {
                                String quantityString = recordingDetailFragment.getResources().getQuantityString(R.plurals.message_delete_track_confirmation, 1, 1);
                                quantityString.getClass();
                                ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
                                Bundle bundle = new Bundle(5);
                                bundle.putInt("KEY_CONFIRMATION_ACTION_CODE", 2);
                                confirmationDialogFragment.setArguments(bundle);
                                confirmationDialogFragment.c0(quantityString);
                                confirmationDialogFragment.f0(recordingDetailFragment.getString(R.string.button_ok));
                                String string = recordingDetailFragment.getString(R.string.button_cancel);
                                string.getClass();
                                confirmationDialogFragment.d0(string);
                                confirmationDialogFragment.b0(recordingDetailFragment.getChildFragmentManager(), "ConfirmationDialogFragment");
                                confirmationDialogFragment.u = new vwh(recordingDetailFragment, (byte) 9);
                            }
                        } else {
                            if (itemId != R.id.recording_details_report_and_block) {
                                return false;
                            }
                            recordingDetailFragment.h0(new zas(recordingDetailFragment, b5));
                        }
                    }
                }
                return true;
            case 2:
                Function0 function0 = (Function0) obj;
                if (menuItem.getItemId() != R.id.report_post) {
                    return false;
                }
                function0.invoke();
                return true;
            case 3:
                kmu kmuVar = UserDetailsFragment.z;
                menuItem.getClass();
                return ((UserDetailsFragment) obj).onOptionsItemSelected(menuItem);
            default:
                vv10 vv10Var = (vv10) obj;
                if (menuItem.getItemId() != 0) {
                    return false;
                }
                vv10Var.f.invoke(Long.valueOf(vv10Var.b), vv10Var.c);
                return true;
        }
    }
}
