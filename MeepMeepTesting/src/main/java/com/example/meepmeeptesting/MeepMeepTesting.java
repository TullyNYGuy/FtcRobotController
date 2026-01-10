package com.example.meepmeeptesting;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.ProfileAccelConstraint;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

public class MeepMeepTesting {
    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(800);

        double headingStart = -90;
        double robotOffsetXStart = 7.5 * Math.cos((Math.toRadians(headingStart)));
        double robotOffsetYStart = 7.5 * Math.sin(Math.toRadians(headingStart));

        double headingDelivery = -135;
        double robotOffsetXDelivery = 7.5 * Math.cos((Math.toRadians(headingDelivery)));
        double robotOffsetYDelivery = 7.5 * Math.sin(Math.toRadians(headingDelivery));

        double headingSample1IntakePose = -106.7812;
        double robotOffsetXSample1IntakePose = 7.5 * Math.cos((Math.toRadians(headingStart)));
        double robotOffsetYSample1IntakePose = 7.5 * Math.sin(Math.toRadians(headingStart));

        double headingSample2IntakePose = -90;
        double robotOffsetXSample2IntakePose = 7.5 * Math.cos((Math.toRadians(headingStart)));
        double robotOffsetYSample2IntakePose = 7.5 * Math.sin(Math.toRadians(headingStart));

        double headingSample3IntakePose = -70;
        double robotOffsetXSample3IntakePose = 7.5 * Math.cos((Math.toRadians(headingStart)));
        double robotOffsetYSample3IntakePose = 7.5 * Math.sin(Math.toRadians(headingStart));

        double headingSample4WaypointPose = -135;
        double robotOffsetXSample4WaypointPose = 7.5 * Math.cos((Math.toRadians(headingDelivery)));
        double robotOffsetYSample4WaypointPose = 7.5 * Math.sin(Math.toRadians(headingDelivery));

        double headingSample4IntakePose = -180;
        double robotOffsetXsample4IntakePose = 7.5 * Math.cos((Math.toRadians(headingSample4IntakePose)));
        double robotOffsetYsample4IntakePose = 7.5 * Math.sin(Math.toRadians(headingSample4IntakePose));

        // Define the robot positions
         Pose2d startAutoPose = new Pose2d(32.5 - robotOffsetXStart, 54.375 - robotOffsetYStart, Math.toRadians(headingStart));
         Pose2d deliveryPose = new Pose2d(51.75 - robotOffsetXDelivery, 51 - robotOffsetYDelivery, Math.toRadians(headingDelivery));
         Pose2d sample1IntakePose = new Pose2d(54.5 - robotOffsetXSample1IntakePose, 44.5 - robotOffsetYSample1IntakePose, Math.toRadians(headingSample1IntakePose));
         Pose2d sample2IntakePose=new Pose2d(57.75 - robotOffsetXSample2IntakePose, 45 - robotOffsetYSample2IntakePose, Math.toRadians(headingSample2IntakePose));
         Pose2d sample3IntakePose=new Pose2d(60.75 - robotOffsetXSample3IntakePose, 43.5 - robotOffsetYSample3IntakePose, Math.toRadians(headingSample3IntakePose));
         Pose2d sample4IntakePose=new Pose2d(16.5 - robotOffsetXsample4IntakePose, 10 - robotOffsetYsample4IntakePose, Math.toRadians(headingSample4IntakePose));
         Pose2d sample4WaypointPose=new Pose2d(43 - robotOffsetXSample4WaypointPose, 23.5 - robotOffsetYSample4WaypointPose, Math.toRadians(headingSample4WaypointPose));
         Pose2d sample5IntakePose=new Pose2d(18.5 - robotOffsetXsample4IntakePose, 5 - robotOffsetYsample4IntakePose, Math.toRadians(headingSample4IntakePose));


        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(50, 50, Math.toRadians(180), Math.toRadians(180), 16.7)
                .build();

        Action startToDelivery = myBot.getDrive().actionBuilder(startAutoPose)
                .splineToLinearHeading(deliveryPose, Math.PI / 2)
                .build();

        Action deliveryToSample1 = myBot.getDrive().actionBuilder(deliveryPose)
                .strafeToLinearHeading(sample1IntakePose.position, sample1IntakePose.heading)
                .build();

        Action sample1ToDelivery = myBot.getDrive().actionBuilder(sample1IntakePose)
                .strafeToLinearHeading(deliveryPose.position, deliveryPose.heading)
                .build();

        Action deliveryToSample2 = myBot.getDrive().actionBuilder(deliveryPose)
                .strafeToLinearHeading(sample2IntakePose.position, sample2IntakePose.heading)
                .build();

        Action sample2ToDelivery = myBot.getDrive().actionBuilder(sample2IntakePose)
                .strafeToLinearHeading(deliveryPose.position, deliveryPose.heading)
                .build();

        Action deliveryToSample3 = myBot.getDrive().actionBuilder(deliveryPose)
                .strafeToLinearHeading(sample3IntakePose.position, sample3IntakePose.heading)
                .build();

        Action sample3ToDelivery = myBot.getDrive().actionBuilder(sample3IntakePose)
                .strafeToLinearHeading(deliveryPose.position, deliveryPose.heading)
                .build();

        Action deliveryToSample4Waypoint = myBot.getDrive().actionBuilder(deliveryPose)
                .strafeToLinearHeading(sample4WaypointPose.position, sample4WaypointPose.heading)
                .splineToSplineHeading(sample4IntakePose, -Math.PI
                )
                .build();

        Action Sample4WaypointToDelivery = myBot.getDrive().actionBuilder(sample4IntakePose)
                .setReversed(true)
                .splineToSplineHeading(sample4WaypointPose, -Math.PI*3/4)
                .strafeToLinearHeading(deliveryPose.position, deliveryPose.heading)
                .build();

        Action deliveryToSample4 = myBot.getDrive().actionBuilder(deliveryPose)
                .splineToSplineHeading(sample4IntakePose, -Math.PI
                        ,new TranslationalVelConstraint(50.0)
                        ,new ProfileAccelConstraint(-50.0, 50.0)
                )
                //.splineToLinearHeading(parkPose, -Math.PI)
                .build();

        Action SubPoseToDelivery = myBot.getDrive().actionBuilder(sample4IntakePose)
                .setReversed(true)
                .splineToLinearHeading(deliveryPose, Math.PI/3
//                ,new TranslationalVelConstraint(75.0)
//                ,new ProfileAccelConstraint(-75.0, 75.0)
                )
                .build();
        Action sample5ToDelivery = myBot.getDrive().actionBuilder(sample5IntakePose)
                .setReversed(true)
                .splineToLinearHeading(deliveryPose, Math.PI/3
//                        ,new TranslationalVelConstraint(75.0)
//                        ,new ProfileAccelConstraint(-75.0, 75.0)
                )
                .build();
       Action sample1ToSample2 = myBot.getDrive().actionBuilder(sample1IntakePose)
                .strafeToLinearHeading(sample2IntakePose.position, sample2IntakePose.heading)
                .build();

       Action sample2ToSample3 = myBot.getDrive().actionBuilder(sample2IntakePose)
                .strafeToLinearHeading(sample3IntakePose.position, sample3IntakePose.heading)
                .build();
       Action sample3ToSubPose = myBot.getDrive().actionBuilder(sample3IntakePose)
                .strafeToLinearHeading(sample4WaypointPose.position, sample4WaypointPose.heading)
                .splineToSplineHeading(sample4IntakePose, -Math.PI
                )
                .build();
        Action sample4ToSample5 = myBot.getDrive().actionBuilder(sample4IntakePose)
                .strafeToLinearHeading(sample5IntakePose.position, sample5IntakePose.heading)
                .build();

        myBot.runAction(sample3ToSubPose);

//        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(0, 0, 0))
//                .lineToX(30)
//                .turn(Math.toRadians(90))
//                .lineToY(30)
//                .turn(Math.toRadians(90))
//                .lineToX(0)
//                .turn(Math.toRadians(90))
//                .lineToY(0)
//                .turn(Math.toRadians(90))
//                .build());

        meepMeep.setBackground(MeepMeep.Background.FIELD_INTO_THE_DEEP_JUICE_DARK)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .start();
    }
}