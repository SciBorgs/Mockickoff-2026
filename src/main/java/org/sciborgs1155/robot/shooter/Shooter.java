package org.sciborgs1155.robot.shooter;

import org.sciborgs1155.lib.Tuning;

import edu.wpi.first.epilogue.NotLogged;
import edu.wpi.first.networktables.DoubleEntry;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter extends SubsystemBase{
    
    @NotLogged private final DoubleEntry tuningP = Tuning.entry("Robot/tuning/slapdown/tuningP", P);
    @NotLogged private final DoubleEntry tuningI = Tuning.entry("Robot/tuning/slapdown/tuningI", I);
    @NotLogged private final DoubleEntry tuningD = Tuning.entry("Robot/tuning/slapdown/tuningD", D);
    @NotLogged private final DoubleEntry tuningS = Tuning.entry("Robot/tuning/slapdown/tuningS", S);
    @NotLogged private final DoubleEntry tuningG = Tuning.entry("Robot/tuning/slapdown/tuningG", G);
    @NotLogged private final DoubleEntry tuningV = Tuning.entry("Robot/tuning/slapdown/tuningV", V);
    @NotLogged private final DoubleEntry tuningA = Tuning.entry("Robot/tuning/slapdown/tuningA", A);

}