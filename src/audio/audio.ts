// Lazily create an audio context only after a user gesture.
export class AudioSystem {
  private context?:AudioContext;
  async unlock(){this.context??=new AudioContext();if(this.context.state==='suspended')await this.context.resume();}
  async suspend(){if(this.context?.state==='running')await this.context.suspend();}
}
