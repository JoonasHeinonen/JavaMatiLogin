const map = L.map('map').setView(
    [61.4978, 23.7610], 12
);

L.tileLayer(
    'https://tile.openstreetmap.org/{z}/{x}/{y}.png',
    {
        attribution: '© OpenStreetMap contributors'
    }
).addTo(map);

map.pm.addControls({
    position: 'topleft',

    drawMarker: true,
    drawCircle: true,
    drawRectangle: true,
    drawPolygon: true,
    drawPolyline: true,

    editMode: true,
    dragMode: true,
    removalMode: true,

    cutPolygon: false,
    rotateMode: false
});

// Make map accessible to other frontend modules
window.map = map;

// Polygon creation event
map.on('pm:create', function(event) {

    const geoJson = JSON.stringify(
        event.layer.toGeoJSON()
    );

    console.log('Created geometry:', geoJson);

    // JavaFX communication will be added here
    if (window.javaBridge) {
        window.javaBridge.onPolygonCreated(geoJson);
    }

});