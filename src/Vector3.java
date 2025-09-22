
public record Vector3(double x, double y, double z) {
    public Vector3 add(Vector3 rhs) {
        return new Vector3(this.x + rhs.x, this.y + rhs.y, this.z + rhs.z);
    }

    public Vector3 sub(Vector3 rhs) {
        return new Vector3(this.x - rhs.x, this.y - rhs.y, this.z - rhs.z);
    }

    public Vector3 mult(double scalar) {
        return new Vector3(this.x * scalar, this.y * scalar, this.z * scalar);
    }

    public Vector3 div(double scalar) {
        return new Vector3(this.x / scalar, this.y / scalar, this.z / scalar);
    }

    public double dot(Vector3 rhs) {
        return this.x * rhs.x + this.y * rhs.y + this.z * rhs.z;
    }

    public double length() {
        return Math.sqrt(this.dot(this));
    }

    public Vector3 normalized() {
        return this.div(this.length());
    }

    public Vector3 cross(Vector3 rhs) {
        return new Vector3(
                this.y * rhs.z - this.z * rhs.y,
                this.z * rhs.x - this.x * rhs.z,
                this.x * rhs.y - this.y * rhs.x
        );
    }

    public double angleRadians(Vector3 rhs) {
        return Math.acos(this.dot(rhs) / (this.length() * rhs.length()));
    }

    public double angleDegrees(Vector3 rhs) {
        return this.angleRadians(rhs) * 180 / Math.PI;
    }
}
