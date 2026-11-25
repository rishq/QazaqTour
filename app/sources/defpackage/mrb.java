package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class mrb {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;
    public static final /* synthetic */ int[] d;

    static {
        int[] iArr = new int[psb.values().length];
        try {
            iArr[psb.BestMatch.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[psb.Closest.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[psb.MostPopular.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[psb.NewlyAdded.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[psb.Seasonal.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        a = iArr;
        int[] iArr2 = new int[zqb.values().length];
        try {
            iArr2[zqb.SearchResults.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[zqb.BoundingBox.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[zqb.Summary.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[zqb.PlaceGeometry.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[zqb.Place.ordinal()] = 5;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[zqb.SearchConfig.ordinal()] = 6;
        } catch (NoSuchFieldError unused11) {
        }
        b = iArr2;
        int[] iArr3 = new int[vqb.values().length];
        try {
            iArr3[vqb.Trail.ordinal()] = 1;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[vqb.Area.ordinal()] = 2;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr3[vqb.Poi.ordinal()] = 3;
        } catch (NoSuchFieldError unused14) {
        }
        c = iArr3;
        int[] iArr4 = new int[uqb.values().length];
        try {
            iArr4[uqb.Polyline.ordinal()] = 1;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr4[uqb.Geoloc.ordinal()] = 2;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr4[uqb.ClusterGeoloc.ordinal()] = 3;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr4[uqb.Activities.ordinal()] = 4;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr4[uqb.AreaId.ordinal()] = 5;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr4[uqb.AreaName.ordinal()] = 6;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr4[uqb.AreaType.ordinal()] = 7;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr4[uqb.AssociatedAreaIds.ordinal()] = 8;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr4[uqb.AvgRating.ordinal()] = 9;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr4[uqb.BackgroundColor.ordinal()] = 10;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr4[uqb.CityName.ordinal()] = 11;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr4[uqb.CountryName.ordinal()] = 12;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr4[uqb.CreatedAt.ordinal()] = 13;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            iArr4[uqb.DifficultyRating.ordinal()] = 14;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            iArr4[uqb.DurationMins.ordinal()] = 15;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            iArr4[uqb.DurationMinsHiking.ordinal()] = 16;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            iArr4[uqb.DurationMinsTrailRunning.ordinal()] = 17;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            iArr4[uqb.DurationMinsMountainBiking.ordinal()] = 18;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            iArr4[uqb.DurationMinsCycling.ordinal()] = 19;
        } catch (NoSuchFieldError unused33) {
        }
        try {
            iArr4[uqb.ElevationGain.ordinal()] = 20;
        } catch (NoSuchFieldError unused34) {
        }
        try {
            iArr4[uqb.ElevationMeters.ordinal()] = 21;
        } catch (NoSuchFieldError unused35) {
        }
        try {
            iArr4[uqb.Exclude.ordinal()] = 22;
        } catch (NoSuchFieldError unused36) {
        }
        try {
            iArr4[uqb.Features.ordinal()] = 23;
        } catch (NoSuchFieldError unused37) {
        }
        try {
            iArr4[uqb.Filters.ordinal()] = 24;
        } catch (NoSuchFieldError unused38) {
        }
        try {
            iArr4[uqb.Guides.ordinal()] = 25;
        } catch (NoSuchFieldError unused39) {
        }
        try {
            iArr4[uqb.HasGuides.ordinal()] = 26;
        } catch (NoSuchFieldError unused40) {
        }
        try {
            iArr4[uqb.Id.ordinal()] = 27;
        } catch (NoSuchFieldError unused41) {
        }
        try {
            iArr4[uqb.IndexedAt.ordinal()] = 28;
        } catch (NoSuchFieldError unused42) {
        }
        try {
            iArr4[uqb.IsClosed.ordinal()] = 29;
        } catch (NoSuchFieldError unused43) {
        }
        try {
            iArr4[uqb.Lat.ordinal()] = 30;
        } catch (NoSuchFieldError unused44) {
        }
        try {
            iArr4[uqb.Length.ordinal()] = 31;
        } catch (NoSuchFieldError unused45) {
        }
        try {
            iArr4[uqb.LocationType.ordinal()] = 32;
        } catch (NoSuchFieldError unused46) {
        }
        try {
            iArr4[uqb.Lng.ordinal()] = 33;
        } catch (NoSuchFieldError unused47) {
        }
        try {
            iArr4[uqb.Name.ordinal()] = 34;
        } catch (NoSuchFieldError unused48) {
        }
        try {
            iArr4[uqb.NumPhotos.ordinal()] = 35;
        } catch (NoSuchFieldError unused49) {
        }
        try {
            iArr4[uqb.NumReviews.ordinal()] = 36;
        } catch (NoSuchFieldError unused50) {
        }
        try {
            iArr4[uqb.ObjectId.ordinal()] = 37;
        } catch (NoSuchFieldError unused51) {
        }
        try {
            iArr4[uqb.Overview.ordinal()] = 38;
        } catch (NoSuchFieldError unused52) {
        }
        try {
            iArr4[uqb.PhotoUrl.ordinal()] = 39;
        } catch (NoSuchFieldError unused53) {
        }
        try {
            iArr4[uqb.PoiCount.ordinal()] = 40;
        } catch (NoSuchFieldError unused54) {
        }
        try {
            iArr4[uqb.Popularity.ordinal()] = 41;
        } catch (NoSuchFieldError unused55) {
        }
        try {
            iArr4[uqb.RouteType.ordinal()] = 42;
        } catch (NoSuchFieldError unused56) {
        }
        try {
            iArr4[uqb.TrailCount.ordinal()] = 43;
        } catch (NoSuchFieldError unused57) {
        }
        try {
            iArr4[uqb.TrailIds.ordinal()] = 44;
        } catch (NoSuchFieldError unused58) {
        }
        try {
            iArr4[uqb.Type.ordinal()] = 45;
        } catch (NoSuchFieldError unused59) {
        }
        try {
            iArr4[uqb.VerifiedMapId.ordinal()] = 46;
        } catch (NoSuchFieldError unused60) {
        }
        try {
            iArr4[uqb.ShortName.ordinal()] = 47;
        } catch (NoSuchFieldError unused61) {
        }
        try {
            iArr4[uqb.Source.ordinal()] = 48;
        } catch (NoSuchFieldError unused62) {
        }
        try {
            iArr4[uqb.Slug.ordinal()] = 49;
        } catch (NoSuchFieldError unused63) {
        }
        try {
            iArr4[uqb.StateName.ordinal()] = 50;
        } catch (NoSuchFieldError unused64) {
        }
        try {
            iArr4[uqb.Subtype.ordinal()] = 51;
        } catch (NoSuchFieldError unused65) {
        }
        try {
            iArr4[uqb.LocationLabel.ordinal()] = 52;
        } catch (NoSuchFieldError unused66) {
        }
        try {
            iArr4[uqb.TypeLabel.ordinal()] = 53;
        } catch (NoSuchFieldError unused67) {
        }
        try {
            iArr4[uqb.BoundaryPath.ordinal()] = 54;
        } catch (NoSuchFieldError unused68) {
        }
        try {
            iArr4[uqb.TrailsCount.ordinal()] = 55;
        } catch (NoSuchFieldError unused69) {
        }
        try {
            iArr4[uqb.ParkDownload.ordinal()] = 56;
        } catch (NoSuchFieldError unused70) {
        }
        try {
            iArr4[uqb.IsInteractive.ordinal()] = 57;
        } catch (NoSuchFieldError unused71) {
        }
        try {
            iArr4[uqb.Description.ordinal()] = 58;
        } catch (NoSuchFieldError unused72) {
        }
        try {
            iArr4[uqb.PhotosCount.ordinal()] = 59;
        } catch (NoSuchFieldError unused73) {
        }
        d = iArr4;
    }
}
