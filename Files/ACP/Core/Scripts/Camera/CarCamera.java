/* @Author ITsMagic */

@AutoWired private SmoothCameraFollow scf;

/// Run only once
void start() {}

/// Repeat every frame
void repeat() {
  SpatialObject target = scf.getTarget();
  if (target != null) {
    if (!target.enabled) {
      target = null;
    } else {
      CarMotor cm = target.findComponent(CarMotor.class);
      if (cm == null || !cm.engineOn) {
        target = null;
      }
    }
  }

  // find a new car to attach to smooth camera follower
  if (target == null) {
    List<Component> cms = WorldController.listAllComponents(CarMotor.class);
    for (int x = 0; x < cms.size(); x++) {
      CarMotor cm = (CarMotor) cms.get(x);
      if (cm.engineOn) {
        target = cm.myObject;
        CarCameraSettings ccs = target.findComponent(CarCameraSettings.class);
        if (ccs != null) {
          scf.distance = ccs.distance;
          scf.height = ccs.height;
        } 
        scf.setTarget(target);
        break;
      }
    }
  }
}